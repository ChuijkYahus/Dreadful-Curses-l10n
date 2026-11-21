package net.swedz.dreadful_abominations.geas.vampirism;

import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffect;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.item.MalumItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.swedz.dreadful_abominations.DAAttributes;
import net.swedz.dreadful_abominations.DAGeasa;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.geas.GeasTooltips;
import net.swedz.dreadful_abominations.mixin.malum.accessor.TotemicRuneCurioItemAccessor;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.function.Consumer;

public abstract class VampirismGeas extends GeasEffect
{
	public VampirismGeas(GeasEffectType type)
	{
		super(type);
	}
	
	public static boolean isVampire(LivingEntity entity)
	{
		return entity != null &&
			   GeasEffectHandler.hasGeasEffect(entity, DAGeasa.SANGUINE_CURSE);
	}
	
	public static VampirismGeas getVampirismOf(LivingEntity entity)
	{
		if(entity == null)
		{
			return null;
		}
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(geas instanceof VampirismGeas vampirismGeas)
			{
				return vampirismGeas;
			}
		}
		return null;
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(LivingEntity entity, Multimap<Holder<Attribute>, AttributeModifier> modifiers)
	{
		this.addAttributeModifier(modifiers, DAAttributes.LIFE_STEAL, this.getLifeStealScale(), AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(modifiers, DAAttributes.LIFE_FEED, this.getLifeFeedScale(), AttributeModifier.Operation.ADD_VALUE);
		return modifiers;
	}
	
	@Override
	public void addTooltipComponents(LivingEntity entity, Consumer<Component> lines, TooltipFlag flag)
	{
		lines.accept(GeasTooltips.positiveEffect(DreadfulAbominations.text().geasEffect().darkVision()));
		super.addTooltipComponents(entity, lines, flag);
		lines.accept(GeasTooltips.positiveEffect(DreadfulAbominations.text().geasEffect().vampiricBite(this.getBiteDamage())));
		lines.accept(GeasTooltips.negativeEffect(DreadfulAbominations.text().geasEffect().burnInSunlight()));
		lines.accept(GeasTooltips.negativeEffect(DreadfulAbominations.text().geasEffect().onlyBloodFood()));
	}
	
	@SuppressWarnings("deprecation")
	private boolean isInSun(LivingEntity entity)
	{
		var level = entity.level();
		if(level.isDay())
		{
			float lightLevel = entity.getLightLevelDependentMagicValue();
			var pos = BlockPos.containing(entity.getX(), entity.getEyeY(), entity.getZ());
			boolean isWet = entity.isInWaterRainOrBubble() || entity.isInPowderSnow || entity.wasInPowderSnow;
			return lightLevel > 0.5 &&
				   entity.getRandom().nextFloat() * 30 < (lightLevel - 0.4) * 2 &&
				   !isWet &&
				   level.canSeeSky(pos);
		}
		return false;
	}
	
	private void burn(LivingEntity entity)
	{
		if(this.isInSun(entity))
		{
			entity.igniteForSeconds(8);
			
			// Immediately trigger Rune of Fiery Embrace so there's no fire ticks
			var curios = CuriosApi.getCuriosInventory(entity);
			if(curios.isPresent())
			{
				var curiosInventory = curios.get();
				var totemCurioFound = curiosInventory.findFirstCurio(MalumItems.RUNE_OF_FIERY_EMBRACE.get());
				if(totemCurioFound.isPresent())
				{
					var item = (TotemicRuneCurioItemAccessor) totemCurioFound.get().stack().getItem();
					item.getEffect().value().applyRuneEffect((ServerLevel) entity.level(), entity);
					entity.extinguishFire();
				}
			}
		}
	}
	
	@Override
	public void update(EntityTickEvent.Pre event, LivingEntity entity)
	{
		if(entity.level().isClientSide())
		{
			return;
		}
		this.burn(entity);
	}
	
	public abstract boolean usesDarkVision();
	
	public abstract float getBiteDamage();
	
	protected abstract float getLifeStealScale();
	
	protected abstract float getLifeFeedScale();
}

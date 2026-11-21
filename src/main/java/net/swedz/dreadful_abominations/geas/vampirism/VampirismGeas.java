package net.swedz.dreadful_abominations.geas.vampirism;

import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffect;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.swedz.dreadful_abominations.DAAttributes;
import net.swedz.dreadful_abominations.DAGeasa;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.geas.GeasTooltips;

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
	
	@Override
	public void update(EntityTickEvent.Pre event, LivingEntity entity)
	{
		// TODO dark vision / night vision
		
		if(this.isInSun(entity))
		{
			// TODO helmet? umbrella?
			// TODO potential synergy with rune of fiery embrace? could skip the ignite here and just apply the rune
			//      effect so theres no annoying flickering
			entity.igniteForSeconds(8);
		}
	}
	
	public abstract float getBiteDamage();
	
	protected abstract float getLifeStealScale();
	
	protected abstract float getLifeFeedScale();
}

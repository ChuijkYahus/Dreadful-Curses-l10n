package net.swedz.dreadful_abominations.geas.vampirism;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.DAGeasa;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.geas.MalumlikeTooltips;
import net.swedz.dreadful_abominations.geas.TransformationGeas;

import java.awt.Color;
import java.util.function.Consumer;

@EventBusSubscriber(modid = DreadfulAbominations.ID)
public final class UmbralCurseGeas extends VampirismGeas implements TransformationGeas
{
	public UmbralCurseGeas()
	{
		super(DAGeasa.UMBRAL_CURSE.get());
	}
	
	private Multimap<Holder<Attribute>, AttributeModifier> createTransformationAttributeModifiers(LivingEntity entity, Multimap<Holder<Attribute>, AttributeModifier> modifiers, boolean hidden)
	{
		this.addAttributeModifier(modifiers, NeoForgeMod.CREATIVE_FLIGHT, 1, AttributeModifier.Operation.ADD_VALUE, hidden);
		this.addAttributeModifier(modifiers, Attributes.SCALE, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, hidden);
		this.addAttributeModifier(modifiers, Attributes.MAX_HEALTH, -0.7, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL, hidden);
		return modifiers;
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(LivingEntity entity, Multimap<Holder<Attribute>, AttributeModifier> modifiers)
	{
		super.createAttributeModifiers(entity, modifiers);
		if(entity != null && entity.hasData(DAAttachments.TRANSFORMATION))
		{
			this.createTransformationAttributeModifiers(entity, modifiers, true);
		}
		return modifiers;
	}
	
	@Override
	protected void addExtraTooltipComponents(LivingEntity entity, Consumer<Component> lines, TooltipFlag flag)
	{
		lines.accept(MalumlikeTooltips.positiveEffect(DreadfulAbominations.text().effect().canTransform(this.getTransformationEntityType())));
	}
	
	@Override
	public void addTooltipComponents(LivingEntity entity, Consumer<Component> lines, TooltipFlag flag)
	{
		super.addTooltipComponents(entity, lines, flag);
		lines.accept(MalumlikeTooltips.negativeEffect(DreadfulAbominations.text().effect().undead()));
		
		lines.accept(Component.empty());
		lines.accept(DreadfulAbominations.text().effect().whenTransformed());
		lines.accept(MalumlikeTooltips.positiveEffect(DreadfulAbominations.text().effect().protectedFromSunlight()));
		for(var entry : this.createTransformationAttributeModifiers(entity, LinkedHashMultimap.create(), false).entries())
		{
			this.addTooltipComponent(entry, lines, flag);
		}
	}
	
	@Override
	public boolean usesDarkVision()
	{
		return false;
	}
	
	@Override
	protected float getLifeStealScale()
	{
		return 0.25f;
	}
	
	@Override
	protected float getLifeFeedScale()
	{
		return 0.1f;
	}
	
	@Override
	protected boolean burnsInSunlight(LivingEntity entity)
	{
		return entity == null || !entity.hasData(DAAttachments.TRANSFORMATION);
	}
	
	@Override
	public EntityType<?> getTransformationEntityType()
	{
		return EntityType.BAT;
	}
	
	@Override
	public void onTransform(LivingEntity entity, boolean state)
	{
		this.setDirty();
		
		// TODO particles and sound
	}
	
	@SubscribeEvent
	private static void onUndeadTarget(LivingChangeTargetEvent event)
	{
		var attacker = event.getEntity();
		var target = event.getNewAboutToBeSetTarget();
		if(!attacker.level().isClientSide() &&
		   target != null &&
		   attacker.getType().is(EntityTypeTags.UNDEAD) &&
		   attacker.getLastAttacker() != target &&
		   GeasEffectHandler.hasGeasEffect(target, DAGeasa.UMBRAL_CURSE))
		{
			event.setCanceled(true);
		}
	}
	
	@Override
	protected void applyAttributeModifiers(LivingEntity entity)
	{
		float healthPercentage = entity.getHealth() / entity.getMaxHealth();
		super.applyAttributeModifiers(entity);
		entity.setHealth(healthPercentage * entity.getMaxHealth());
	}
	
	@Override
	public Color getPrimaryColor()
	{
		return Color.WHITE;
	}
	
	@Override
	public Color getSecondaryColor()
	{
		return null;
	}
	
	@Override
	public Color getParticlesPrimaryColor()
	{
		return Color.RED;
	}
	
	@Override
	public Color getParticlesSecondaryColor()
	{
		return Color.BLACK;
	}
}

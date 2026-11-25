package net.swedz.dreadful_abominations.geas.vampirism;

import com.google.common.collect.Multimap;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.DAGeasa;
import net.swedz.dreadful_abominations.geas.TransformationGeas;

public final class LordOfTheNightGeas extends VampirismGeas implements TransformationGeas
{
	public LordOfTheNightGeas()
	{
		super(DAGeasa.LORD_OF_THE_NIGHT.get());
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(LivingEntity entity, Multimap<Holder<Attribute>, AttributeModifier> modifiers)
	{
		super.createAttributeModifiers(entity, modifiers);
		if(entity != null && entity.hasData(DAAttachments.TRANSFORMATION))
		{
			// TODO this works, but 1. is included in tooltip and 2. can get messed up by other mods or commands modifying entity scale
			this.addAttributeModifier(modifiers, Attributes.SCALE, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
		}
		return modifiers;
	}
	
	@Override
	public boolean usesDarkVision()
	{
		return false;
	}
	
	@Override
	protected float getLifeStealScale()
	{
		return 0.20f;
	}
	
	@Override
	protected float getLifeFeedScale()
	{
		return 0.1f;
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
}

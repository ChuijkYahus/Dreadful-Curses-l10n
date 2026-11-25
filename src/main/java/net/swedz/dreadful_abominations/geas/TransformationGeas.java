package net.swedz.dreadful_abominations.geas;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

public interface TransformationGeas
{
	EntityType<?> getTransformationEntityType();
	
	void onTransform(LivingEntity entity, boolean state);
	
	static TransformationGeas getTransformationOf(LivingEntity entity)
	{
		if(entity == null)
		{
			return null;
		}
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(geas instanceof TransformationGeas transformationGeas)
			{
				return transformationGeas;
			}
		}
		return null;
	}
}

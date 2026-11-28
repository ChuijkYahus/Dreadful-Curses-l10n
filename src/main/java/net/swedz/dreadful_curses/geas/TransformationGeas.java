package net.swedz.dreadful_curses.geas;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.network.packet.TransformationEffectPacket;

public interface TransformationGeas
{
	EntityType<?> getTransformationEntityType();
	
	default void onTransform(LivingEntity entity, boolean state)
	{
		if(this.hasTransformationEffect(entity, state))
		{
			var level = entity.level();
			if(level instanceof ServerLevel serverLevel)
			{
				new TransformationEffectPacket(entity.getId(), state)
						.broadcastToClients(serverLevel, (other) -> other != entity);
			}
			else if(level.isClientSide())
			{
				this.onTransformEffect(entity, state);
			}
		}
	}
	
	boolean hasTransformationEffect(LivingEntity entity, boolean state);
	
	default void onTransformEffect(LivingEntity entity, boolean state)
	{
	}
	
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

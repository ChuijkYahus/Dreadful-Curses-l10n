package net.swedz.dreadful_curses.geas;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.network.packet.TransformationEffectPacket;

public interface TransformationGeas
{
	ResourceLocation COOLDOWN_KEY = DreadfulCurses.id("transformation_cooldown");
	
	EntityType<?> getTransformationEntityType();
	
	long getTransformationCooldown();
	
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
}

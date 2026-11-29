package net.swedz.dreadful_curses.geas;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Consumer;

public interface ConditionalGeas
{
	default boolean canSwear(LivingEntity entity)
	{
		return true;
	}
	
	default void appendRequirementTooltip(Consumer<Component> lines)
	{
	}
	
	default void beforeSwear(LivingEntity entity)
	{
	}
	
	default void afterForswear(LivingEntity entity)
	{
	}
}

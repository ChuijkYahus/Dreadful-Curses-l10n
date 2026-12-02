package net.swedz.dreadful_curses.geas;

import com.google.common.collect.Lists;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Enemy;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulTags;

import java.util.List;

public final class CursedGeasHelper
{
	public static boolean isCursed(LivingEntity entity)
	{
		if(entity.hasData(DreadfulAttachments.LINGERING_CURSE))
		{
			return true;
		}
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(geas.type.is(DreadfulTags.Geasa.IS_CURSE))
			{
				return true;
			}
		}
		return false;
	}
	
	public static boolean isMonstrous(LivingEntity entity)
	{
		return entity.getType().getCategory() == MobCategory.MONSTER ||
			   entity instanceof Enemy ||
			   CursedGeasHelper.isCursed(entity);
	}
	
	public static <T> List<T> getAllGeasaOf(
			LivingEntity entity,
			Class<T> type
	)
	{
		if(entity == null)
		{
			return List.of();
		}
		List<T> matches = Lists.newArrayList();
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(type.isAssignableFrom(geas.getClass()))
			{
				matches.add(type.cast(geas));
			}
		}
		return matches;
	}
	
	public static <T> T getGeasOf(
			LivingEntity entity,
			Class<T> type
	)
	{
		if(entity == null)
		{
			return null;
		}
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(type.isAssignableFrom(geas.getClass()))
			{
				return type.cast(geas);
			}
		}
		return null;
	}
}

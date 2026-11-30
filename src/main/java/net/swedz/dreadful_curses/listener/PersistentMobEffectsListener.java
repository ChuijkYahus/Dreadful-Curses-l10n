package net.swedz.dreadful_curses.listener;

import com.google.common.collect.Lists;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulTags;

import java.util.List;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class PersistentMobEffectsListener
{
	@SubscribeEvent(priority = EventPriority.HIGHEST)
	private static void onPlayerDeath(LivingDeathEvent event)
	{
		if(!(event.getEntity() instanceof Player player))
		{
			return;
		}
		
		List<MobEffectInstance> persistentEffects = Lists.newArrayList();
		for(var effect : player.getActiveEffects())
		{
			if(effect.getEffect().is(DreadfulTags.MobEffects.PERSISTS_ON_DEATH))
			{
				persistentEffects.add(new MobEffectInstance(effect));
			}
		}
		if(!persistentEffects.isEmpty())
		{
			player.setData(DreadfulAttachments.PERSISTED_MOB_EFFECTS, persistentEffects);
		}
	}
	
	@SubscribeEvent
	private static void onClonePlayer(PlayerEvent.Clone event)
	{
		if(!event.isWasDeath())
		{
			return;
		}
		var before = event.getOriginal();
		var after = event.getEntity();
		if(before.hasData(DreadfulAttachments.PERSISTED_MOB_EFFECTS))
		{
			var effects = before.getData(DreadfulAttachments.PERSISTED_MOB_EFFECTS);
			for(var effect : effects)
			{
				after.addEffect(effect);
			}
		}
	}
}

package net.swedz.dreadful_curses.lingeringcurse;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.FakeCreeperHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.FakeWardenHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.FakeWitherHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.Hallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.HeartbeatHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.LevitationHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.SpontaneousCombustionHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.StarvingHallucination;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.VexesHallucination;

import java.util.function.Supplier;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class LingeringCurse
{
	public static void curse(
			LivingEntity entity,
			int amount
	)
	{
		int curseLevel = entity.getData(DreadfulAttachments.LINGERING_CURSE);
		curseLevel += amount;
		entity.setData(DreadfulAttachments.LINGERING_CURSE, curseLevel);
	}
	
	private static WeightedRandomList<WeightedEntry.Wrapper<Supplier<Hallucination>>> getHallucinations()
	{
		return WeightedRandomList.create(
				WeightedEntry.wrap(FakeWardenHallucination::new, 1),
				WeightedEntry.wrap(VexesHallucination::new, 4),
				WeightedEntry.wrap(FakeCreeperHallucination::new, 8),
				WeightedEntry.wrap(HeartbeatHallucination::new, 16),
				WeightedEntry.wrap(StarvingHallucination::new, 16),
				WeightedEntry.wrap(LevitationHallucination::new, 16),
				WeightedEntry.wrap(SpontaneousCombustionHallucination::new, 16),
				WeightedEntry.wrap(FakeWitherHallucination::new, 8)
		);
	}
	
	private static void hallucinate(
			ServerLevel level,
			ServerPlayer player
	)
	{
		var entry = getHallucinations().getRandom(player.getRandom());
		if(entry.isPresent())
		{
			var hallucination = entry.get().data().get();
			player.setData(DreadfulAttachments.CURRENT_HALLUCINATION, hallucination);
			hallucination.start(level, player);
		}
	}
	
	@SubscribeEvent
	private static void increaseVisibility(LivingEvent.LivingVisibilityEvent event)
	{
		if(event.getEntity().getData(DreadfulAttachments.LINGERING_CURSE) > 0)
		{
			event.modifyVisibility(3);
		}
	}
	
	@SubscribeEvent
	private static void onTick(EntityTickEvent.Post event)
	{
		if(event.getEntity() instanceof ServerPlayer player &&
		   player.level() instanceof ServerLevel level)
		{
			if(player.tickCount > 0 &&
			   player.tickCount % (2 * 60 * 20) == 0 &&
			   player.hasData(DreadfulAttachments.LINGERING_CURSE))
			{
				int curseLevel = player.getData(DreadfulAttachments.LINGERING_CURSE);
				if(curseLevel > 0)
				{
					hallucinate(level, player);
					curseLevel--;
					if(curseLevel <= 0)
					{
						player.removeData(DreadfulAttachments.LINGERING_CURSE);
					}
					else
					{
						player.setData(DreadfulAttachments.LINGERING_CURSE, curseLevel);
					}
				}
				else
				{
					player.removeData(DreadfulAttachments.LINGERING_CURSE);
				}
			}
			
			if(player.hasData(DreadfulAttachments.CURRENT_HALLUCINATION))
			{
				var hallucination = player.getData(DreadfulAttachments.CURRENT_HALLUCINATION);
				if(!hallucination.tick(level, player))
				{
					hallucination.end(level, player);
					player.removeData(DreadfulAttachments.CURRENT_HALLUCINATION);
				}
			}
		}
	}
}

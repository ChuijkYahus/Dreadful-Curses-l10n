package net.swedz.dreadful_curses.listener;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.tesseract.neoforge.visibility.EntityVisibility;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class HallucinatedEntityListener
{
	public static boolean canSeeHallucination(
			Entity hallucinator,
			Entity hallucination
	)
	{
		if(hallucination != null &&
		   hallucination.hasData(DreadfulAttachments.HALLUCINATED_BY))
		{
			var hallucinatedBy = hallucination.getData(DreadfulAttachments.HALLUCINATED_BY);
			return hallucinator.getUUID().equals(hallucinatedBy);
		}
		return true;
	}
	
	@SubscribeEvent
	private static void onVisibility(LivingEvent.LivingVisibilityEvent event)
	{
		if(!canSeeHallucination(event.getLookingEntity(), event.getEntity()))
		{
			event.modifyVisibility(0);
		}
	}
	
	@SubscribeEvent
	private static void onTarget(LivingChangeTargetEvent event)
	{
		var hallucination = event.getEntity();
		var target = event.getNewAboutToBeSetTarget();
		if(hallucination.hasData(DreadfulAttachments.HALLUCINATED_BY))
		{
			var hallucinatedBy = hallucination.getData(DreadfulAttachments.HALLUCINATED_BY);
			if(target == null ||
			   !target.getUUID().equals(hallucinatedBy))
			{
				var hallucinator = hallucination.level() instanceof ServerLevel level ? level.getEntity(hallucinatedBy) : null;
				if(hallucinator instanceof LivingEntity hallucinatorLiving &&
				   hallucinator.distanceToSqr(hallucination) < Mth.square(100))
				{
					event.setNewAboutToBeSetTarget(hallucinatorLiving);
				}
				else if(target != null)
				{
					event.setCanceled(true);
				}
			}
		}
	}
	
	@SubscribeEvent
	private static void onAddEntity(EntityJoinLevelEvent event)
	{
		var hallucination = event.getEntity();
		if(hallucination.hasData(DreadfulAttachments.HALLUCINATED_BY))
		{
			var hallucinatedBy = hallucination.getData(DreadfulAttachments.HALLUCINATED_BY);
			
			EntityVisibility.setVisibleByDefault(hallucination, false);
			EntityVisibility.setVisibilityFor(hallucination, hallucinatedBy, true);
		}
	}
}

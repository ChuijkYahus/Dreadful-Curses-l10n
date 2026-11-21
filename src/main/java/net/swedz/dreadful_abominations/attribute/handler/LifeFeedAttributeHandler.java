package net.swedz.dreadful_abominations.attribute.handler;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.swedz.dreadful_abominations.DAAttributes;
import net.swedz.dreadful_abominations.DreadfulAbominations;

@EventBusSubscriber(modid = DreadfulAbominations.ID)
public final class LifeFeedAttributeHandler
{
	@SubscribeEvent
	private static void onPostDamage(LivingDamageEvent.Post event)
	{
		var source = event.getSource();
		var target = event.getEntity();
		var attacker = source.getEntity() instanceof LivingEntity livingAttacker ? livingAttacker : target.getLastAttacker();
		
		if(attacker == null ||
		   !attacker.equals(event.getSource().getEntity()))
		{
			return;
		}
		
		if(attacker.getHealth() >= attacker.getMaxHealth() &&
		   attacker instanceof Player player &&
		   attacker.getAttributes().hasAttribute(DAAttributes.LIFE_FEED))
		{
			double lifeFeed = attacker.getAttributeValue(DAAttributes.LIFE_FEED);
			if(lifeFeed > 0)
			{
				float totalFeed = Math.round(event.getNewDamage() * lifeFeed);
				int feed = Math.round(totalFeed);
				float chanceAdditional = feed < totalFeed ? totalFeed - feed : 0;
				if(chanceAdditional > 0 && attacker.level().random.nextFloat() < chanceAdditional)
				{
					feed++;
				}
				player.getFoodData().eat(feed, 0);
			}
		}
	}
}

package net.swedz.dreadful_abominations.attribute.handler;

import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.swedz.dreadful_abominations.DAAttributes;
import net.swedz.dreadful_abominations.DreadfulAbominations;

@EventBusSubscriber(modid = DreadfulAbominations.ID)
public final class LifeStealAttributeHandler
{
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onPostDamage(LivingDamageEvent.Post event)
	{
		var source = event.getSource();
		var target = event.getEntity();
		var attacker = source.getEntity() instanceof LivingEntity livingAttacker ? livingAttacker : target.getLastAttacker();
		
		if(attacker == null ||
		   !attacker.equals(event.getSource().getEntity()) ||
		   !attacker.getAttributes().hasAttribute(DAAttributes.LIFE_STEAL))
		{
			return;
		}
		
		double lifeSteal = attacker.getAttributeValue(DAAttributes.LIFE_STEAL);
		if(lifeSteal > 0)
		{
			float heal = (float) (event.getNewDamage() * lifeSteal);
			attacker.heal(heal);
		}
	}
}

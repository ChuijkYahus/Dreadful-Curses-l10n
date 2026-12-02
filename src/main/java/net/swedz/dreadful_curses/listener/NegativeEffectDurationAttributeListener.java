package net.swedz.dreadful_curses.listener;

import com.google.common.primitives.Ints;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.swedz.dreadful_curses.DreadfulAttributes;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulTags;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class NegativeEffectDurationAttributeListener
{
	@SubscribeEvent
	private static void onEffectApplicable(MobEffectEvent.Applicable event)
	{
		var entity = event.getEntity();
		var effect = event.getEffectInstance();
		var type = effect.getEffect().value();
		
		if(entity.level().isClientSide() ||
		   effect.isInfiniteDuration() ||
		   !type.getCategory().equals(MobEffectCategory.HARMFUL) ||
		   effect.getEffect().is(DreadfulTags.MobEffects.BYPASSES_NEGATIVE_EFFECT_DURATION_ATTRIBUTE))
		{
			return;
		}
		
		double negativeEffectDuration = entity.getAttributeValue(DreadfulAttributes.NEGATIVE_EFFECT_DURATION);
		if(negativeEffectDuration == 0)
		{
			event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
		}
		else if(negativeEffectDuration != 1)
		{
			int originalDuration = effect.getDuration();
			int scaledDuration = Ints.saturatedCast(Math.round(originalDuration * negativeEffectDuration));
			if(scaledDuration <= 0)
			{
				event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
				return;
			}
			effect.duration = scaledDuration;
		}
	}
}

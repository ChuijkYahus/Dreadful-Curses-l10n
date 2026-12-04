package net.swedz.dreadful_curses.effect;

import net.minecraft.util.Unit;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.EffectCure;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;

import java.util.Set;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class RevealedEffect extends MobEffect
{
	public static int getColor(LivingEntity entity)
	{
		boolean isCursed = CursedGeasHelper.isCursed(entity);
		return isCursed ? 0xFFFF0000 : 0xFFFFFFFF;
	}
	
	public RevealedEffect()
	{
		super(MobEffectCategory.HARMFUL, 0x94A061);
	}
	
	@Override
	public void fillEffectCures(
			Set<EffectCure> cures,
			MobEffectInstance effectInstance
	)
	{
	}
	
	@SubscribeEvent
	private static void onAdded(MobEffectEvent.Added event)
	{
		if(event.getEffectInstance().getEffect().is(DreadfulMobEffects.REVEALED.getKey()))
		{
			event.getEntity().setData(DreadfulAttachments.REVEALED, Unit.INSTANCE);
		}
	}
	
	@SubscribeEvent
	private static void onRemove(MobEffectEvent.Remove event)
	{
		if(event.getEffect().is(DreadfulMobEffects.REVEALED.getKey()))
		{
			event.getEntity().removeData(DreadfulAttachments.REVEALED);
		}
	}
	
	@SubscribeEvent
	private static void onExpired(MobEffectEvent.Expired event)
	{
		if(event.getEffectInstance().getEffect().is(DreadfulMobEffects.REVEALED.getKey()))
		{
			event.getEntity().removeData(DreadfulAttachments.REVEALED);
		}
	}
}

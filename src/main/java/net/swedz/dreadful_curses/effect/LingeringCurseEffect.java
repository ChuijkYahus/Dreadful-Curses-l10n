package net.swedz.dreadful_curses.effect;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.EffectCure;
import net.swedz.dreadful_curses.DreadfulMobEffects;

import java.util.Set;

public final class LingeringCurseEffect extends MobEffect
{
	public LingeringCurseEffect()
	{
		super(MobEffectCategory.HARMFUL, 0x000000);
	}
	
	public static void curse(LivingEntity entity)
	{
		int amplifier = 0;
		if(entity.hasEffect(DreadfulMobEffects.LINGERING_CURSE))
		{
			amplifier = entity.getEffect(DreadfulMobEffects.LINGERING_CURSE).getAmplifier() + 1;
		}
		amplifier = Mth.clamp(amplifier, 0, 9);
		entity.addEffect(new MobEffectInstance(
				DreadfulMobEffects.LINGERING_CURSE,
				60 * 60 * 20,
				amplifier,
				true,
				false,
				false
		));
	}
	
	@Override
	public void fillEffectCures(Set<EffectCure> cures, MobEffectInstance instance)
	{
	}
}

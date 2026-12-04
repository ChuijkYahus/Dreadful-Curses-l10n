package net.swedz.dreadful_curses.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.EffectCure;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;

import java.util.Set;

public final class ShiftersBaneEffect extends MobEffect
{
	public ShiftersBaneEffect()
	{
		super(MobEffectCategory.HARMFUL, 0xFF3E54);
	}
	
	@Override
	public void fillEffectCures(
			Set<EffectCure> cures,
			MobEffectInstance effectInstance
	)
	{
	}
	
	@Override
	public void onEffectAdded(
			LivingEntity entity,
			int amplifier
	)
	{
		super.onEffectAdded(entity, amplifier);
		
		if(entity.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			var geas = CursedGeasHelper.getGeasOf(entity, TransformationGeas.class);
			if(geas != null)
			{
				TransformationGeas.doTransformation(geas, entity, false, true);
				CursedGeasHelper.karma(entity, entity.getMaxHealth() * 0.25f);
			}
		}
	}
}

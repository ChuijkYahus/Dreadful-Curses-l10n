package net.swedz.dreadful_curses.effect;

import com.sammy.malum.registry.common.MalumDamageTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import team.lodestar.lodestone.helpers.DamageTypeHelper;
import team.lodestar.lodestone.registry.common.LodestoneAttributes;

public final class GuiltMobEffect extends MobEffect
{
	public static void bestowGuilt(LivingEntity entity, boolean increment)
	{
		int duration = 30 * 20;
		int amplifier = 0;
		if(entity.hasEffect(DreadfulMobEffects.GUILT))
		{
			var effect = entity.getEffect(DreadfulMobEffects.GUILT);
			if(increment)
			{
				duration += effect.getDuration();
				duration = Mth.clamp(duration, 0, 10 * 60 * 20);
				amplifier = effect.getAmplifier() + 1;
				amplifier = Mth.clamp(amplifier, 0, 4);
			}
			else
			{
				amplifier = effect.getAmplifier();
			}
		}
		entity.addEffect(new MobEffectInstance(
				DreadfulMobEffects.GUILT,
				duration,
				amplifier,
				true,
				true
		));
	}
	
	public GuiltMobEffect()
	{
		super(MobEffectCategory.HARMFUL, 0x4118F4);
		
		this.addAttributeModifier(
				Attributes.ATTACK_DAMAGE,
				DreadfulCurses.id("effect.guilt.attack_damage"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				this::curve
		);
		
		this.addAttributeModifier(
				LodestoneAttributes.MAGIC_DAMAGE,
				DreadfulCurses.id("effect.guilt.magic_damage"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				this::curve
		);
	}
	
	private double curve(int amplifier)
	{
		return (amplifier + 1) * -0.1f;
	}
	
	@Override
	public void onEffectStarted(
			LivingEntity entity,
			int amplifier
	)
	{
		entity.hurt(DamageTypeHelper.create(entity.level(), MalumDamageTypes.KARMIC), entity.getMaxHealth() * 0.1f);
	}
}

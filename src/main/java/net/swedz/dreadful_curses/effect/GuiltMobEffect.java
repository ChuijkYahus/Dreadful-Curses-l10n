package net.swedz.dreadful_curses.effect;

import com.sammy.malum.registry.common.MalumDamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import team.lodestar.lodestone.helpers.DamageTypeHelper;
import team.lodestar.lodestone.registry.common.LodestoneAttributes;

public final class GuiltMobEffect extends MobEffect
{
	public static void bestow(
			LivingEntity entity,
			boolean increment
	)
	{
		CursedGeasHelper.bestowEffect(
				entity,
				DreadfulMobEffects.GUILT,
				30 * 20,
				10 * 60 * 20,
				4,
				increment
		);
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

package net.swedz.dreadful_curses.effect;

import com.sammy.malum.registry.common.MalumAttributes;
import it.unimi.dsi.fastutil.ints.Int2DoubleFunction;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.common.EffectCure;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import team.lodestar.lodestone.registry.common.LodestoneAttributes;

import java.util.Set;

// TODO maybe this should be a geas so the slot is not available... how evil
public final class LingeringCurseEffect extends MobEffect
{
	public LingeringCurseEffect()
	{
		super(MobEffectCategory.HARMFUL, 0x000000);
		
		Int2DoubleFunction debuff = (amp) -> (amp + 1) * -0.1f;
		
		this.addAttributeModifier(
				MalumAttributes.HEALING_MULTIPLIER,
				DreadfulCurses.id("effect.lingering_curse.healing_multiplier"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				debuff
		);
		
		this.addAttributeModifier(
				LodestoneAttributes.MAGIC_RESISTANCE,
				DreadfulCurses.id("effect.lingering_curse.magic_resistance"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				(amp) -> (amp + 1) * -0.1f
		);
		
		this.addAttributeModifier(
				Attributes.ARMOR,
				DreadfulCurses.id("effect.lingering_curse.armor"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				debuff
		);
		
		this.addAttributeModifier(
				Attributes.ARMOR_TOUGHNESS,
				DreadfulCurses.id("effect.lingering_curse.armor_toughness"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				debuff
		);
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

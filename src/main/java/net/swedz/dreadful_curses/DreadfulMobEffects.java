package net.swedz.dreadful_curses;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.dreadful_curses.effect.BolsteringMightMobEffect;
import net.swedz.dreadful_curses.effect.GuiltMobEffect;
import net.swedz.dreadful_curses.effect.RevealedEffect;
import net.swedz.dreadful_curses.effect.ShiftersBaneEffect;

import java.util.function.Supplier;

public final class DreadfulMobEffects
{
	private static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, DreadfulCurses.ID);
	
	public static final DeferredHolder<MobEffect, BolsteringMightMobEffect> BOLSTERING_MIGHT = create(
			"bolstering_might",
			"Bolstering Might",
			BolsteringMightMobEffect::new
	);
	
	public static final DeferredHolder<MobEffect, GuiltMobEffect> GUILT = create(
			"guilt",
			"Guilt",
			GuiltMobEffect::new
	);
	
	public static final DeferredHolder<MobEffect, RevealedEffect> REVEALED = create(
			"revealed",
			"Revealed",
			RevealedEffect::new
	);
	
	public static final DeferredHolder<MobEffect, ShiftersBaneEffect> SHIFTERS_BANE = create(
			"shifters_bane",
			"Shifter's Bane",
			ShiftersBaneEffect::new
	);
	
	private static <E extends MobEffect> DeferredHolder<MobEffect, E> create(
			String name,
			String englishName,
			Supplier<E> supplier
	)
	{
		LanguageDatagenProvider.include(Util.makeDescriptionId("effect", DreadfulCurses.id(name)), englishName);
		return REGISTRY.register(name, supplier);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

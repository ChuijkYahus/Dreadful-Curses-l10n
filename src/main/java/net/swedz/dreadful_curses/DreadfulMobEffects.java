package net.swedz.dreadful_curses;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.dreadful_curses.effect.LingeringCurseEffect;

import java.util.function.Supplier;

public final class DreadfulMobEffects
{
	private static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, DreadfulCurses.ID);
	
	public static final DeferredHolder<MobEffect, LingeringCurseEffect> LINGERING_CURSE = create(
			"lingering_curse",
			"Lingering Curse",
			LingeringCurseEffect::new
	);
	
	private static <E extends MobEffect> DeferredHolder<MobEffect, E> create(String name, String englishName, Supplier<E> supplier)
	{
		LanguageDatagenProvider.include(Util.makeDescriptionId("effect", DreadfulCurses.id(name)), englishName);
		return REGISTRY.register(name, supplier);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

package net.swedz.dreadful_curses;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;

import java.util.function.Supplier;

public final class DreadfulSounds
{
	private static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, DreadfulCurses.ID);
	
	public static final Supplier<SoundEvent> LINGERING_CURSE_HEARTBEAT  = createVariableRangeEvent("lingering_curse.heartbeat", "Heartbeat");
	public static final Supplier<SoundEvent> LINGERING_CURSE_STARVATION = createVariableRangeEvent("lingering_curse.starvation", "Curse of Starvation");
	public static final Supplier<SoundEvent> LINGERING_CURSE_LEVITATION = createVariableRangeEvent("lingering_curse.levitation", "Curse of Levitation");
	
	private static Supplier<SoundEvent> createVariableRangeEvent(
			String name,
			String englishName
	)
	{
		var id = DreadfulCurses.id(name);
		LanguageDatagenProvider.include(id.toLanguageKey("subtitles"), englishName);
		return REGISTRY.register(name, () -> SoundEvent.createVariableRangeEvent(id));
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

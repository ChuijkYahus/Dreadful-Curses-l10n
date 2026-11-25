package net.swedz.dreadful_abominations;

import com.sammy.malum.core.systems.geas.GeasEffect;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.core.systems.registry.DeferredGeasTypes;
import com.sammy.malum.core.systems.registry.GeasHolder;
import com.sammy.malum.core.systems.registry.SpiritHolder;
import com.sammy.malum.core.systems.spirit.type.SpiritArcanaType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.dreadful_abominations.geas.vampirism.LordOfTheNightGeas;
import net.swedz.dreadful_abominations.geas.vampirism.SanguineCurseGeas;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

import static com.sammy.malum.registry.common.magic.MalumSpiritTypes.*;

public final class DAGeasa
{
	private static final DeferredGeasTypes REGISTRY = DeferredGeasTypes.create(DreadfulAbominations.ID);
	
	public static final GeasHolder<GeasEffectType> SANGUINE_CURSE = register(
			"sanguine_curse",
			"Sanguine Curse",
			"Reject thy humanity",
			SanguineCurseGeas::new,
			List.of(UMBRAL_SPIRIT)
	);
	
	public static final GeasHolder<GeasEffectType> LORD_OF_THE_NIGHT = register(
			"lord_of_the_night",
			"Lord of the Night",
			"Reject thy humanity",
			LordOfTheNightGeas::new,
			List.of(UMBRAL_SPIRIT)
	);
	
	public static Collection<DeferredHolder<GeasEffectType, ? extends GeasEffectType>> values()
	{
		return REGISTRY.getEntries();
	}
	
	private static GeasHolder<GeasEffectType> register(
			String name,
			String englishName,
			String subtext,
			Supplier<GeasEffect> effect,
			List<SpiritHolder<SpiritArcanaType>> spiritTypes
	)
	{
		LanguageDatagenProvider.include(DreadfulAbominations.ID + ".gui.geas." + name, englishName);
		LanguageDatagenProvider.include(DreadfulAbominations.ID + ".gui.geas." + name + ".tooltip", subtext);
		return REGISTRY.register(name, () -> new GeasEffectType(effect, spiritTypes));
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

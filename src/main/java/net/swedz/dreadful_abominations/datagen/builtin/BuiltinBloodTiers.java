package net.swedz.dreadful_abominations.datagen.builtin;

import com.google.common.collect.Maps;
import net.minecraft.world.item.Rarity;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/// Should only be referenced by datagen.
public final class BuiltinBloodTiers
{
	private static final Map<String, BloodTier> VALUES      = Maps.newHashMap();
	private static final Map<BloodTier, String> NAME_LOOKUP = Maps.newHashMap();
	
	public static final BloodTier BESTIAL = create(
			"bestial",
			"Bestial",
			new BloodTier(
					Rarity.COMMON,
					0x480000,
					new BloodTier.EntityPredicate(
							Optional.empty(),
							Optional.empty()
					),
					2,
					new BloodTier.Food(4, 2.4f, List.of()),
					Optional.empty()
			)
	);
	
	public static final BloodTier MORTAL = create(
			"mortal",
			"Mortal",
			new BloodTier(
					Rarity.COMMON,
					0xA10000,
					new BloodTier.EntityPredicate(
							Optional.of(DATags.EntityTypes.MORTAL_BLOODED),
							Optional.empty()
					),
					4,
					new BloodTier.Food(8, 12.8f, List.of()),
					Optional.empty()
			)
	);
	
	public static final BloodTier INNOCENT = create(
			"innocent",
			"Innocent",
			new BloodTier(
					Rarity.UNCOMMON,
					0xE125DA,
					new BloodTier.EntityPredicate(
							Optional.empty(),
							Optional.of(true)
					),
					6,
					new BloodTier.Food(12, 12.8f, List.of()),
					Optional.of(new BloodTier.Particles(
							0xFFFFFF,
							0.75f
					))
			)
	);
	
	public static final BloodTier LEGENDARY = create(
			"legendary",
			"Legendary",
			new BloodTier(
					Rarity.UNCOMMON,
					0xE67600,
					new BloodTier.EntityPredicate(
							Optional.of(DATags.EntityTypes.LEGENDARY_BLOODED),
							Optional.empty()
					),
					8,
					new BloodTier.Food(20, 20f, List.of()),
					Optional.of(new BloodTier.Particles(
							0xD7C100,
							0.75f
					))
			)
	);
	
	private static BloodTier create(
			String name,
			String englishName,
			BloodTier tier
	)
	{
		VALUES.put(name, tier);
		NAME_LOOKUP.put(tier, name);
		
		LanguageDatagenProvider.include(
				DreadfulAbominations.id(name).toLanguageKey("blood_tier"),
				englishName
		);
		
		LanguageDatagenProvider.include(
				DreadfulAbominations.id("blood_bottle." + name).toLanguageKey("item"),
				englishName + " Blood Bottle"
		);
		
		return tier;
	}
	
	public static Map<String, BloodTier> values()
	{
		return Collections.unmodifiableMap(VALUES);
	}
	
	public static String lookupName(BloodTier tier)
	{
		return NAME_LOOKUP.get(tier);
	}
}

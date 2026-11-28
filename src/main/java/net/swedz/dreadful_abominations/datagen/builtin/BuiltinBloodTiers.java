package net.swedz.dreadful_abominations.datagen.builtin;

import com.google.common.collect.Maps;
import com.sammy.malum.client.screen.codex.pages.BookPage;
import net.minecraft.resources.ResourceKey;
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
			"""
			Mundane creatures, such as animals and monsters, bear bestial blood. This is the weakest of all bloods, \
			only granting a small amount of strength to the dagger.\
			""",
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
			"""
			Sapience is a beautiful thing, though the blood yielded by such creatures is noticeably stronger than that \
			of the common farm animal. I best be careful not to do away with my morals...\
			""",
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
			"""
			Betrayal. Only the most twisted amongst us would think of doing such a thing. Though, the void does not \
			lie... Blood of a friend slain by its most trusted ally is described to be quite powerful.\
			""",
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
			"""
			Whether it be an ancient dragon, an undead abomination, or a guardian of cities long lost to time, it is \
			no secret that the blood of such creatures yields immense power.\
			""",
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
			String codexText,
			BloodTier tier
	)
	{
		VALUES.put(name, tier);
		NAME_LOOKUP.put(tier, name);
		
		var id = DreadfulAbominations.id(name);
		
		LanguageDatagenProvider.include(
				id.toLanguageKey("blood_tier"),
				englishName
		);
		
		LanguageDatagenProvider.include(
				id.toLanguageKey("item." + DreadfulAbominations.ID + ".blood_bottle"),
				englishName + " Blood Bottle"
		);
		
		LanguageDatagenProvider.include(
				id.toLanguageKey(BookPage.HEADLINE + "." + DreadfulAbominations.ID + ".bloodlust.blood_tier"),
				englishName + " Blood"
		);
		LanguageDatagenProvider.include(
				id.toLanguageKey(BookPage.TEXT + "." + DreadfulAbominations.ID + ".bloodlust.blood_tier", "text"),
				codexText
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
	
	public static ResourceKey<BloodTier> getKey(BloodTier tier)
	{
		return ResourceKey.create(BloodTier.KEY, DreadfulAbominations.id(lookupName(tier)));
	}
}

package net.swedz.dreadful_abominations.book;

import com.google.common.collect.Lists;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.swedz.dreadful_abominations.DAComponents;
import net.swedz.dreadful_abominations.DAGeasa;
import net.swedz.dreadful_abominations.DAItems;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.codex.CodexEntryBuilder;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.datagen.builtin.BuiltinBloodTiers;
import net.swedz.dreadful_abominations.text.DAStyles;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static com.sammy.malum.client.screen.codex.WidgetDesignType.*;
import static com.sammy.malum.client.screen.codex.WidgetDesignType.FillingType.*;
import static com.sammy.malum.client.screen.codex.WidgetDesignType.FrameType.*;

public final class CursedBookPages
{
	private static final List<Supplier<CodexEntryBuilder>> VALUES = Lists.newArrayList();
	
	public static final Supplier<CodexEntryBuilder> ORIGIN = include(CursedBookPages::origin);
	
	private static CodexEntryBuilder origin()
	{
		return new CodexEntryBuilder
				(
						"origin",
						DAItems.ENCYCLOPEDIA_OF_CURSES,
						"Encyclopedia of Curses",
						"Dreadful curses upon thy soul",
						0,
						0,
						true
				)
				.withTitleStyle(DAStyles.BOOK_ENTRY_TITLE)
				.design(GRAND, WITHERED, DARK)
				
				.addPage()
				.headline(
						"Encyclopedia of Curses",
						"""
						Upon the revelation of geasa, the question has always lingered in the back of my mind: what \
						may take place if one imbues oneself with a curse? This book appears to have my answers. These \
						curses come with an overwhelming sense of dread that I can't quite shake off. Perhaps I should \
						exercise caution before bestowing one upon myself...\
						"""
				)
				.end()
				
				.addPage()
				.text(
						"""
						That being said, these curses do not seem to be so powerful that I cannot forswear them like \
						any other geas. Doing so will not be without penalties however, temporary though they may be.\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> BLOODLUST = include(CursedBookPages::bloodlust);
	
	private static CodexEntryBuilder bloodlust()
	{
		var builder = new CodexEntryBuilder
				(
						"bloodlust",
						DAItems.BLOODLUST,
						"Bloodlust",
						"Dipped in the blood of your victims",
						-1,
						2,
						false
				)
				.withTitleStyle(DAStyles.BOOK_ENTRY_TITLE)
				.design(SMALL, WITHERED, DARK)
				
				.addPage()
				.headline(
						"Bloodlust",
						"""
						It seems the tales of sanguimancers may have had a modicum of truth to them. This dagger \
						absorbs the blood of its victims, empowering the blade the more blood it contains within. The \
						quality of the blood definitely has an effect on its strength as well.\
						"""
				)
				.end()
				
				.addPage()
				.recipeSpiritInfusion(DAItems.BLOODLUST)
				.end();
		
		for(var entry : bloodTiers())
		{
			var stack = new ItemStack(DAItems.BLOOD_BOTTLE);
			if(entry.reference().isPresent())
			{
				stack.set(DAComponents.BLOOD_TIER, entry.reference().get());
			}
			stack.getItem().verifyComponentsAfterLoad(stack);
			builder.addPage()
					.headlineRaw(
							entry.id().toLanguageKey(DreadfulAbominations.ID + ".bloodlust.blood_tier"),
							stack,
							entry.id().toLanguageKey(DreadfulAbominations.ID + ".bloodlust.blood_tier", "text")
					)
					.end();
		}
		
		return builder;
	}
	
	private record BloodTierEntry(
			ResourceLocation id,
			BloodTier tier,
			Optional<Holder.Reference<BloodTier>> reference
	)
	{
	}
	
	private static List<BloodTierEntry> bloodTiers()
	{
		Stream<BloodTierEntry> stream;
		if(DatagenModLoader.isRunningDataGen())
		{
			stream = BuiltinBloodTiers.values().values().stream()
					.map((tier) -> new BloodTierEntry(
							DreadfulAbominations.id(BuiltinBloodTiers.lookupName(tier)),
							tier,
							Optional.empty()
					));
		}
		else
		{
			var level = Minecraft.getInstance().level;
			if(level == null)
			{
				return List.of();
			}
			stream = level.registryAccess().lookupOrThrow(BloodTier.KEY)
					.listElements()
					.map((reference) -> new BloodTierEntry(
							reference.getKey().location(),
							reference.value(),
							Optional.of(reference)
					));
		}
		return stream
				.sorted(Comparator.comparing((entry) -> entry.tier().damageAdditional()))
				.toList();
	}
	
	public static final Supplier<CodexEntryBuilder> SANGUINE_CURSE = include(CursedBookPages::sanguineCurse);
	
	private static CodexEntryBuilder sanguineCurse()
	{
		return new CodexEntryBuilder
				(
						DAGeasa.SANGUINE_CURSE,
						"Sanguine Curse",
						"Reject thy humanity",
						0,
						2,
						false
				)
				.withTitleStyle(DAStyles.BOOK_ENTRY_TITLE)
				.design(DEFAULT, WITHERED, DARK)
				
				.addPage()
				.geas(
						DAGeasa.SANGUINE_CURSE,
						"""
						Reject your humanity.
						-Dark Vision
						-Steal the life of your enemies, which heals and feeds you\
						""",
						"""
						The sun is a deadly laser.
						-Your dark vision lacks color
						-Natural sunlight burns
						-Only blood satiates you\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> UMBRAL_CURSE = include(CursedBookPages::umbralCurse);
	
	private static CodexEntryBuilder umbralCurse()
	{
		return new CodexEntryBuilder
				(
						DAGeasa.UMBRAL_CURSE,
						"Umbral Curse",
						"Embrace the darkness",
						0,
						3,
						false
				)
				.withTitleStyle(DAStyles.BOOK_ENTRY_TITLE)
				.design(GILDED, WITHERED, DARK)
				
				.addPage()
				.geas(
						DAGeasa.UMBRAL_CURSE,
						"""
						Evolve your vampirism to its pinnacle.
						-Improved Dark Vision
						-Improved life steal and life feed
						-Transform into a bat, granting flight and protection from the sun\
						""",
						"""
						Consequences of immortality.
						-You are undead
						-Your desire for blood grows ever stronger
						-While transformed, your health is greatly reduced\
						"""
				)
				.end();
	}
	
	private static Supplier<CodexEntryBuilder> include(Supplier<CodexEntryBuilder> entry)
	{
		VALUES.add(entry);
		return entry;
	}
	
	public static void loadDatagen()
	{
		values().forEach(CodexEntryBuilder::includeDatagen);
	}
	
	public static List<CodexEntryBuilder> values()
	{
		return VALUES.stream().map(Supplier::get).toList();
	}
}

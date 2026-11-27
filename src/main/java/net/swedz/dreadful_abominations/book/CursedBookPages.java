package net.swedz.dreadful_abominations.book;

import com.google.common.collect.Lists;
import com.sammy.malum.client.screen.codex.PlacedBookEntryBuilder;
import com.sammy.malum.client.screen.codex.pages.BookPage;
import com.sammy.malum.client.screen.codex.pages.recipe.SoulBindingPage;
import com.sammy.malum.client.screen.codex.pages.text.GeasInfoPage;
import com.sammy.malum.client.screen.codex.pages.text.HeadlineTextPage;
import com.sammy.malum.client.screen.codex.pages.text.TextPage;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.swedz.dreadful_abominations.DAGeasa;
import net.swedz.dreadful_abominations.DAItems;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import static com.sammy.malum.client.screen.codex.WidgetDesignType.*;
import static com.sammy.malum.client.screen.codex.WidgetDesignType.FillingType.*;
import static com.sammy.malum.client.screen.codex.WidgetDesignType.FrameType.*;

public final class CursedBookPages
{
	private static final List<PageEntry> VALUES = Lists.newArrayList();
	
	public static final PageEntry ORIGIN = include(new StandardEntry(
			"origin",
			"Encyclopedia of Curses",
			"Dreadful curses upon thy soul",
			new String[]{
					"""
					Upon the revelation of geasa, the question has always lingered in the back of my mind: what may \
					take place if one imbues oneself with a curse? This book appears to have my answers. These curses \
					come with an overwhelming sense of dread that I can't quite shake off. Perhaps I should exercise \
					caution before bestowing one upon myself...\
					""",
					"""
					That being said, these curses do not seem to be so powerful that I cannot forswear them like any \
					other geas. Though it seems not without penalties, albeit temporary.\
					"""
			},
			0,
			0,
			(builder) -> builder
					.configureWidget((entry) -> entry
							.setIcon(DAItems.ENCYCLOPEDIA_OF_CURSES)
							.setDesign(GRAND, WITHERED, DARK)
							.setOrigin())
					.withTitleStyle((style) -> style.withColor(ChatFormatting.RED))
	));
	
	public static final PageEntry BLOODLUST = include(new StandardEntry(
			"bloodlust",
			"Bloodlust",
			"Dipped in the blood of your enemies",
			new String[]{
					// TODO
					"""
					Some stuff about the dagger goes here...\
					"""
			},
			-1,
			2,
			(builder) -> builder
					.configureWidget((entry) -> entry
							.setIcon(DAItems.BLOODLUST)
							.setDesign(SMALL, WITHERED, DARK)
							.setOrigin())
					.withTitleStyle((style) -> style.withColor(ChatFormatting.RED))
	));
	
	public static final PageEntry SANGUINE_CURSE = include(new GeasEntry(
			DAGeasa.SANGUINE_CURSE,
			"Sanguine Curse",
			"A path of blood",
			// TODO
			"""
					Vampire cool\
					""",
			"""
					Vampire evil\
					""",
			0,
			2,
			(builder) -> builder
					.configureWidget((entry) -> entry
							.setDesign(DEFAULT, WITHERED, DARK))
					.withTitleStyle((style) -> style.withColor(ChatFormatting.RED))
	));
	
	public static final PageEntry UMBRAL_CURSE = include(new GeasEntry(
			DAGeasa.UMBRAL_CURSE,
			"Umbral Curse",
			"Accept your destiny",
			// TODO
			"""
					Vampire really cool\
					""",
			// TODO
			"""
					Vampire really evil\
					""",
			0,
			3,
			(builder) -> builder
					.configureWidget((entry) -> entry
							.setDesign(GILDED, WITHERED, DARK))
					.withTitleStyle((style) -> style.withColor(ChatFormatting.RED))
	));
	
	// TODO probably can clean this up a bit more. would be nice to be able to reload entries at runtime
	
	private static PageEntry include(PageEntry entry)
	{
		VALUES.add(entry);
		return entry;
	}
	
	public static void loadDatagen()
	{
		values().forEach(PageEntry::datagen);
	}
	
	public static List<PageEntry> values()
	{
		return Collections.unmodifiableList(VALUES);
	}
	
	public interface PageEntry
	{
		String id();
		
		default String identifier()
		{
			return DreadfulAbominations.ID + "." + this.id();
		}
		
		int x();
		
		int y();
		
		void datagen();
		
		void build(PlacedBookEntryBuilder builder);
	}
	
	private record StandardEntry(
			String id,
			String header,
			String description,
			String[] pages,
			int x,
			int y,
			Consumer<PlacedBookEntryBuilder> builder
	) implements PageEntry
	{
		@Override
		public void datagen()
		{
			LanguageDatagenProvider.include("malum.gui.book.entry." + this.identifier(), header);
			LanguageDatagenProvider.include(BookPage.HEADLINE + "." + this.identifier(), header);
			LanguageDatagenProvider.include("malum.gui.book.entry." + this.identifier() + ".description", description);
			for(int index = 0; index < pages.length; index++)
			{
				LanguageDatagenProvider.include(BookPage.TEXT + "." + this.identifier() + "." + (index + 1), pages[index]);
			}
		}
		
		@Override
		public void build(PlacedBookEntryBuilder builder)
		{
			this.builder.accept(builder);
			for(int index = 0; index < pages.length; index++)
			{
				if(index == 0)
				{
					builder.addPage(new HeadlineTextPage(this.identifier(), this.identifier() + "." + (index + 1)));
				}
				else
				{
					builder.addPage(new TextPage(this.identifier() + "." + (index + 1)));
				}
			}
		}
	}
	
	private record GeasEntry(
			Holder<GeasEffectType> geas,
			String header,
			String description,
			String positives,
			String negatives,
			int x,
			int y,
			Consumer<PlacedBookEntryBuilder> builder
	) implements PageEntry
	{
		@Override
		public String id()
		{
			return geas.value().getRegistryName().getPath();
		}
		
		@Override
		public void datagen()
		{
			LanguageDatagenProvider.include("malum.gui.book.entry." + this.identifier(), header);
			LanguageDatagenProvider.include(BookPage.HEADLINE + "." + this.identifier(), header);
			LanguageDatagenProvider.include("malum.gui.book.entry." + this.identifier() + ".description", description);
			LanguageDatagenProvider.include(geas.value().getDetailedPros(), positives);
			LanguageDatagenProvider.include(geas.value().getDetailedCons(), negatives);
		}
		
		@Override
		public void build(PlacedBookEntryBuilder builder)
		{
			builder
					.configureWidget((widget) -> widget
							.setIcon(geas)
							.setDesign(DEFAULT, SOULWOOD, DARK))
					.addPage(SoulBindingPage.fromGeas(geas))
					.addPage(new GeasInfoPage(geas))
					.afterUmbralCrystal();
			this.builder.accept(builder);
		}
	}
}

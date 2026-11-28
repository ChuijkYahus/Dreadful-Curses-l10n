package net.swedz.dreadful_curses.datagen.client.provider;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulItems;
import net.swedz.dreadful_curses.DreadfulKeybinds;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.book.CursedBookPages;
import net.swedz.tesseract.neoforge.lang.LangInstance;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;

import java.util.Map;
import java.util.Set;

public final class LanguageDatagenProvider extends LanguageProvider
{
	private static final Map<String, String>  ENTRIES   = Maps.newHashMap();
	private static final Set<LangInstance<?>> INSTANCES = Sets.newHashSet();
	
	public static void include(String key, String value)
	{
		ENTRIES.put(key, value);
	}
	
	public static void include(LangInstance<?> instance)
	{
		INSTANCES.add(instance);
	}
	
	public LanguageDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), DreadfulCurses.ID, "en_us");
	}
	
	@Override
	protected void addTranslations()
	{
		CursedBookPages.loadDatagen();
		
		for(var entry : ENTRIES.entrySet())
		{
			this.add(entry.getKey(), entry.getValue());
		}
		
		for(var instance : INSTANCES)
		{
			instance.datagen(this);
		}
		
		for(ItemHolder item : DreadfulItems.values())
		{
			this.add(item.asItem(), item.identifier().englishName());
		}
		
		for(var keybind : DreadfulKeybinds.Registry.getMappings())
		{
			this.add(keybind.descriptionId(), keybind.englishName());
		}
		
		this.add(DreadfulKeybinds.CATEGORY, DreadfulCurses.NAME);
		
		this.addTag(() -> DreadfulTags.Items.VAMPIRE_FOODS, "Vampire Foods");
		
		this.add(DreadfulCurses.id(DreadfulCurses.ID).toLanguageKey("itemGroup"), DreadfulCurses.NAME);
	}
}

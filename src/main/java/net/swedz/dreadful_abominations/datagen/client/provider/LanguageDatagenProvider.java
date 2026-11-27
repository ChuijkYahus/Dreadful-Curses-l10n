package net.swedz.dreadful_abominations.datagen.client.provider;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.DAItems;
import net.swedz.dreadful_abominations.DAKeybinds;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.book.CursedBookPages;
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
		super(event.getGenerator().getPackOutput(), DreadfulAbominations.ID, "en_us");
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
		
		for(ItemHolder item : DAItems.values())
		{
			this.add(item.asItem(), item.identifier().englishName());
		}
		
		for(var keybind : DAKeybinds.Registry.getMappings())
		{
			this.add(keybind.descriptionId(), keybind.englishName());
		}
		
		this.add(DAKeybinds.CATEGORY, DreadfulAbominations.NAME);
		
		this.addTag(() -> DATags.Items.VAMPIRE_FOODS, "Vampire Foods");
		
		this.add(DreadfulAbominations.id(DreadfulAbominations.ID).toLanguageKey("itemGroup"), DreadfulAbominations.NAME);
	}
}

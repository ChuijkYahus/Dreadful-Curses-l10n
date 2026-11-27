package net.swedz.dreadful_abominations;

import com.google.common.collect.Maps;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_abominations.datagen.client.provider.ItemModelsDatagenProvider;
import net.swedz.dreadful_abominations.item.BloodBottleItem;
import net.swedz.dreadful_abominations.item.BloodlustItem;
import net.swedz.dreadful_abominations.item.EncyclopediaOfCursesItem;
import net.swedz.tesseract.neoforge.registry.SortOrder;
import net.swedz.tesseract.neoforge.registry.common.CommonModelBuilders;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public final class DAItems
{
	public static final ItemHolder<EncyclopediaOfCursesItem> ENCYCLOPEDIA_OF_CURSES = create
			(
					"encyclopedia_of_curses",
					"Encyclopedia of Curses",
					EncyclopediaOfCursesItem::new,
					DASortOrder.BOOK
			)
			.withModelBuilder(CommonModelBuilders::generated)
			.register();
	
	public static final ItemHolder<BloodBottleItem> BLOOD_BOTTLE = create
			(
					"blood_bottle",
					"Blood Bottle",
					BloodBottleItem::new,
					DASortOrder.RESOURCES
			)
			.tag(DATags.Items.VAMPIRE_FOODS)
			.withModel(ItemModelsDatagenProvider::bloodTieredGenerated)
			.register();
	
	public static final ItemHolder<BloodlustItem> BLOODLUST = create
			(
					"bloodlust",
					"Bloodlust",
					BloodlustItem::new,
					DASortOrder.GEAR
			)
			.tag(ItemTags.SWORDS)
			.withModel(ItemModelsDatagenProvider::bloodTieredHandheld)
			.register();
	
	public static Set<ItemHolder> values()
	{
		return Set.copyOf(Registry.HOLDERS.values());
	}
	
	public static ItemHolder valueOf(String id)
	{
		return Registry.HOLDERS.get(id);
	}
	
	private static <Type extends Item> ItemHolder<Type> create(
			String id,
			String englishName,
			Function<Item.Properties, Type> creator,
			SortOrder sortOrder
	)
	{
		ItemHolder<Type> holder = new ItemHolder<>(DreadfulAbominations.id(id), englishName, Registry.ITEMS, creator).sorted(sortOrder);
		Registry.include(holder);
		return holder;
	}
	
	public static final class Registry
	{
		public static final  DeferredRegister.Items  ITEMS   = DeferredRegister.createItems(DreadfulAbominations.ID);
		private static final Map<String, ItemHolder> HOLDERS = Maps.newHashMap();
		
		private static void init(IEventBus bus)
		{
			ITEMS.register(bus);
		}
		
		public static void include(ItemHolder holder)
		{
			HOLDERS.put(holder.identifier().id(), holder);
		}
	}
	
	public static void init(IEventBus bus)
	{
		Registry.init(bus);
	}
}

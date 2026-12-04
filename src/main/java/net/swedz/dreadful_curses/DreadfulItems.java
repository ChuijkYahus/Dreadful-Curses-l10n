package net.swedz.dreadful_curses;

import com.google.common.collect.Maps;
import com.sammy.malum.common.item.food.BottledDrinkItem;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.datagen.client.provider.ItemModelsDatagenProvider;
import net.swedz.dreadful_curses.item.BloodBottleItem;
import net.swedz.dreadful_curses.item.BloodlustItem;
import net.swedz.dreadful_curses.item.EncyclopediaOfCursesItem;
import net.swedz.dreadful_curses.item.huntsmanseye.MedallionOfTheHuntsmansThirdEyeItem;
import net.swedz.dreadful_curses.item.shiftersbane.ShiftersBaneArrowItem;
import net.swedz.dreadful_curses.item.shiftersbane.SplashShiftersBaneItem;
import net.swedz.tesseract.neoforge.registry.SortOrder;
import net.swedz.tesseract.neoforge.registry.common.CommonModelBuilders;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public final class DreadfulItems
{
	public static final ItemHolder<EncyclopediaOfCursesItem> ENCYCLOPEDIA_OF_CURSES = create
			(
					"encyclopedia_of_curses",
					"Encyclopedia of Curses",
					EncyclopediaOfCursesItem::new,
					DreadfulSortOrder.BOOK
			)
			.withModelBuilder(CommonModelBuilders::generated)
			.register();
	
	public static final ItemHolder<BloodBottleItem> BLOOD_BOTTLE = create
			(
					"blood_bottle",
					"Blood Bottle",
					BloodBottleItem::new,
					DreadfulSortOrder.RESOURCES
			)
			.tag(DreadfulTags.Items.VAMPIRE_FOODS)
			.withModel(ItemModelsDatagenProvider::bloodTieredGenerated)
			.register();
	
	public static final ItemHolder<BloodlustItem> BLOODLUST = create
			(
					"bloodlust",
					"Bloodlust",
					BloodlustItem::new,
					DreadfulSortOrder.GEAR
			)
			.tag(ItemTags.SWORDS, DreadfulTags.Items.CURSED)
			.withModel(ItemModelsDatagenProvider::bloodTieredHandheld)
			.register();
	
	public static final ItemHolder<MedallionOfTheHuntsmansThirdEyeItem> MEDALLION_OF_THE_HUNTSMANS_THIRD_EYE = create
			(
					"medallion_of_the_huntsmans_third_eye",
					"Medallion of the Huntsman's Third Eye",
					MedallionOfTheHuntsmansThirdEyeItem::new,
					DreadfulSortOrder.GEAR
			)
			.withModelBuilder(CommonModelBuilders::generated)
			.register();
	
	public static final ItemHolder<ShiftersBaneArrowItem> SHIFTERS_BANE_ARROW = create
			(
					"shifters_bane_arrow",
					"Arrow of Shifter's Bane",
					ShiftersBaneArrowItem::new,
					DreadfulSortOrder.GEAR
			)
			.tag(ItemTags.ARROWS)
			.withModelBuilder(CommonModelBuilders::generated)
			.register();
	
	public static final ItemHolder<BottledDrinkItem> SHIFTERS_BANE_BOTTLE = create
			(
					"shifters_bane",
					"Bottle of Shifter's Bane",
					BottledDrinkItem::new,
					DreadfulSortOrder.GEAR
			)
			.withModelBuilder(CommonModelBuilders::generated)
			.withProperties((p) -> p.food(new FoodProperties.Builder()
					.alwaysEdible()
					.effect(
							() -> new MobEffectInstance(
									DreadfulMobEffects.SHIFTERS_BANE,
									60 * 20
							),
							1
					)
					.usingConvertsTo(Items.GLASS_BOTTLE)
					.build()))
			.register();
	
	public static final ItemHolder<SplashShiftersBaneItem> SHIFTERS_BANE_SPLASH_BOTTLE = create
			(
					"shifters_bane_splash",
					"Splash Bottle of Shifter's Bane",
					SplashShiftersBaneItem::new,
					DreadfulSortOrder.GEAR
			)
			.withModelBuilder(CommonModelBuilders::generated)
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
		ItemHolder<Type> holder = new ItemHolder<>(DreadfulCurses.id(id), englishName, Registry.ITEMS, creator).sorted(sortOrder);
		Registry.include(holder);
		return holder;
	}
	
	public static final class Registry
	{
		public static final  DeferredRegister.Items  ITEMS   = DeferredRegister.createItems(DreadfulCurses.ID);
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

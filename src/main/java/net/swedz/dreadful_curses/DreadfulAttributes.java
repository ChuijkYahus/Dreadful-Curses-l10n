package net.swedz.dreadful_curses;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.attribute.BaseZeroPercentageRangedAttribute;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;

public final class DreadfulAttributes
{
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, DreadfulCurses.ID);
	
	public static final ResourceLocation BASE_LIFE_STEAL_ID = DreadfulCurses.id("base_life_steal");
	
	public static final DeferredHolder<Attribute, Attribute> LIFE_STEAL = register(
			"life_steal",
			"Life Steal",
			0,
			2,
			BASE_LIFE_STEAL_ID
	);
	
	public static final ResourceLocation BASE_LIFE_FEED_ID = DreadfulCurses.id("base_life_feed");
	
	public static final DeferredHolder<Attribute, Attribute> LIFE_FEED = register(
			"life_feed",
			"Life Feed",
			0,
			2,
			BASE_LIFE_FEED_ID
	);
	
	private static DeferredHolder<Attribute, Attribute> register(
			String name,
			String englishName,
			double minValue,
			double maxValue,
			ResourceLocation baseId
	)
	{
		var descriptionId = DreadfulCurses.id(name).toLanguageKey("attribute.name.generic");
		LanguageDatagenProvider.include(descriptionId, englishName);
		return REGISTRY.register(
				name,
				() -> new BaseZeroPercentageRangedAttribute(descriptionId, minValue, maxValue, baseId)
						.setSyncable(true)
		);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
		
		bus.addListener((EntityAttributeModificationEvent event) ->
				event.getTypes().forEach((entityType) ->
				{
					for(var entry : REGISTRY.getEntries())
					{
						event.add(entityType, entry);
					}
				}));
	}
}

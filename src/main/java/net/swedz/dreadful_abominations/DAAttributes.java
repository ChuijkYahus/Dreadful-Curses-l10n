package net.swedz.dreadful_abominations;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_abominations.attribute.BaseZeroPercentageRangedAttribute;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;

public final class DAAttributes
{
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, DreadfulAbominations.ID);
	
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
	
	public static final DeferredHolder<Attribute, Attribute> LIFE_STEAL = register(
			"life_steal",
			"Life Steal",
			0,
			2
	);
	
	public static final DeferredHolder<Attribute, Attribute> LIFE_FEED = register(
			"life_feed",
			"Life Feed",
			0,
			2
	);
	
	private static DeferredHolder<Attribute, Attribute> register(
			String name,
			String englishName,
			double minValue,
			double maxValue
	)
	{
		var descriptionId = DreadfulAbominations.id(name).toLanguageKey("attribute.name.generic");
		LanguageDatagenProvider.include(descriptionId, englishName);
		return REGISTRY.register(
				name,
				() -> new BaseZeroPercentageRangedAttribute(descriptionId, minValue, maxValue)
						.setSyncable(true)
		);
	}
}

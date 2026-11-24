package net.swedz.dreadful_abominations;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.swedz.dreadful_abominations.component.blood.BloodTier;

public final class DATags
{
	public interface Items
	{
		TagKey<Item> VAMPIRE_FOODS = TagKey.create(Registries.ITEM, DreadfulAbominations.id("vampire_foods"));
	}
	
	public interface EntityTypes
	{
		TagKey<EntityType<?>> BLOODLESS = TagKey.create(Registries.ENTITY_TYPE, DreadfulAbominations.id("bloodless"));
		
		TagKey<EntityType<?>> MORTAL_BLOODED    = TagKey.create(Registries.ENTITY_TYPE, DreadfulAbominations.id("mortal_blooded"));
		TagKey<EntityType<?>> LEGENDARY_BLOODED = TagKey.create(Registries.ENTITY_TYPE, DreadfulAbominations.id("legendary_blooded"));
	}
	
	public interface BloodTiers
	{
		TagKey<BloodTier> FALLBACK = TagKey.create(BloodTier.KEY, DreadfulAbominations.id("fallback"));
	}
}

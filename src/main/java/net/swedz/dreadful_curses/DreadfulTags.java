package net.swedz.dreadful_curses;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.swedz.dreadful_curses.component.blood.BloodTier;

public final class DreadfulTags
{
	public interface Items
	{
		TagKey<Item> VAMPIRE_FOODS = TagKey.create(Registries.ITEM, DreadfulCurses.id("vampire_foods"));
	}
	
	public interface EntityTypes
	{
		TagKey<EntityType<?>> BLOODLESS = TagKey.create(Registries.ENTITY_TYPE, DreadfulCurses.id("bloodless"));
		
		TagKey<EntityType<?>> MORTAL_BLOODED    = TagKey.create(Registries.ENTITY_TYPE, DreadfulCurses.id("mortal_blooded"));
		TagKey<EntityType<?>> LEGENDARY_BLOODED = TagKey.create(Registries.ENTITY_TYPE, DreadfulCurses.id("legendary_blooded"));
	}
	
	public interface BloodTiers
	{
		TagKey<BloodTier> FALLBACK = TagKey.create(BloodTier.KEY, DreadfulCurses.id("fallback"));
	}
}

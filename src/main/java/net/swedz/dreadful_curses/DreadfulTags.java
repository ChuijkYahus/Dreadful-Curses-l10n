package net.swedz.dreadful_curses;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.magic.MalumGeasEffectTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.swedz.dreadful_curses.component.blood.BloodTier;

public final class DreadfulTags
{
	public interface Items
	{
		TagKey<Item> VAMPIRE_FOODS = create("vampire_foods");
		
		private static TagKey<Item> create(String path)
		{
			return TagKey.create(Registries.ITEM, DreadfulCurses.id(path));
		}
	}
	
	public interface EntityTypes
	{
		TagKey<EntityType<?>> BLOODLESS = create("bloodless");
		
		TagKey<EntityType<?>> MORTAL_BLOODED    = create("mortal_blooded");
		TagKey<EntityType<?>> LEGENDARY_BLOODED = create("legendary_blooded");
		
		private static TagKey<EntityType<?>> create(String path)
		{
			return TagKey.create(Registries.ENTITY_TYPE, DreadfulCurses.id(path));
		}
	}
	
	public interface BloodTiers
	{
		TagKey<BloodTier> FALLBACK = create("fallback");
		
		private static TagKey<BloodTier> create(String path)
		{
			return TagKey.create(BloodTier.KEY, DreadfulCurses.id(path));
		}
	}
	
	public interface Geasa
	{
		TagKey<GeasEffectType> IS_CURSE                 = create("is_curse");
		TagKey<GeasEffectType> INCOMPATIBLE_WITH_CURSES = create("incompatible_with_curses");
		
		private static TagKey<GeasEffectType> create(String path)
		{
			return TagKey.create(MalumGeasEffectTypes.GEAS_TYPES_KEY, DreadfulCurses.id(path));
		}
	}
}

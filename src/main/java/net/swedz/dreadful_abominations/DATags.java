package net.swedz.dreadful_abominations;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class DATags
{
	public interface Items
	{
		TagKey<Item> VAMPIRE_FOODS = TagKey.create(Registries.ITEM, DreadfulAbominations.id("vampire_foods"));
	}
}

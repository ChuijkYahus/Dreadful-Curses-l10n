package net.swedz.dreadful_abominations.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;

public final class EntityTypeTagDatagenProvider extends EntityTypeTagsProvider
{
	public EntityTypeTagDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), event.getLookupProvider(), DreadfulAbominations.ID, event.getExistingFileHelper());
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DATags.EntityTypes.BLOODLESS)
				.addTag(EntityTypeTags.UNDEAD)
				.add(EntityType.IRON_GOLEM)
				.add(EntityType.SNOW_GOLEM)
				.add(EntityType.ARMOR_STAND)
				.addOptional(ResourceLocation.fromNamespaceAndPath("dummmmmmy", "target_dummy"));
		
		this.tag(DATags.EntityTypes.MORTAL_BLOODED)
				.add(EntityType.VILLAGER)
				.add(EntityType.WANDERING_TRADER)
				.add(EntityType.PLAYER);
		
		this.tag(DATags.EntityTypes.LEGENDARY_BLOODED)
				.addTag(Tags.EntityTypes.BOSSES)
				.add(EntityType.WARDEN);
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}

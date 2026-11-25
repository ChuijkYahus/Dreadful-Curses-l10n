package net.swedz.dreadful_abominations.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.DreadfulAbominations;

public final class DamageTypeTagDatagenProvider extends DamageTypeTagsProvider
{
	public DamageTypeTagDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), event.getLookupProvider(), DreadfulAbominations.ID, event.getExistingFileHelper());
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}

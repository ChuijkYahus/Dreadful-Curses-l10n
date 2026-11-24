package net.swedz.dreadful_abominations.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.datagen.builtin.BuiltinBloodTiers;
import net.swedz.tesseract.neoforge.helper.datagen.DynamicRegistryTagDatagenProvider;

public final class BloodTierTagDatagenProvider extends DynamicRegistryTagDatagenProvider<BloodTier>
{
	public BloodTierTagDatagenProvider(GatherDataEvent event)
	{
		super(
				event.getGenerator().getPackOutput(),
				BloodTier.KEY,
				event.getLookupProvider(),
				BuiltinBloodTiers::lookupName,
				DreadfulAbominations.ID,
				event.getExistingFileHelper()
		);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DATags.BloodTiers.FALLBACK)
				.add(BuiltinBloodTiers.BESTIAL);
	}
}

package net.swedz.dreadful_curses.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import net.swedz.dreadful_curses.datagen.builtin.BuiltinBloodTiers;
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
				DreadfulCurses.ID,
				event.getExistingFileHelper()
		);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DreadfulTags.BloodTiers.FALLBACK)
				.add(BuiltinBloodTiers.BESTIAL);
	}
}

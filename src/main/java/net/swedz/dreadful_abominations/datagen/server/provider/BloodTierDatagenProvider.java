package net.swedz.dreadful_abominations.datagen.server.provider;

import net.minecraft.data.worldgen.BootstrapContext;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.datagen.builtin.BuiltinBloodTiers;
import net.swedz.tesseract.neoforge.helper.datagen.DynamicRegistryDataProvider;

public final class BloodTierDatagenProvider extends DynamicRegistryDataProvider<BloodTier>
{
	public BloodTierDatagenProvider(BootstrapContext<BloodTier> context)
	{
		super(context, DreadfulAbominations.ID, BloodTier.KEY);
	}
	
	@Override
	public void run()
	{
		BuiltinBloodTiers.values().forEach(this::add);
	}
}

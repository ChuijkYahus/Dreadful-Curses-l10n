package net.swedz.dreadful_curses.datagen.server.provider;

import net.minecraft.data.worldgen.BootstrapContext;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import net.swedz.dreadful_curses.datagen.builtin.BuiltinBloodTiers;
import net.swedz.tesseract.neoforge.helper.datagen.DynamicRegistryDataProvider;

public final class BloodTierDatagenProvider extends DynamicRegistryDataProvider<BloodTier>
{
	public BloodTierDatagenProvider(BootstrapContext<BloodTier> context)
	{
		super(context, DreadfulCurses.ID, BloodTier.KEY);
	}
	
	@Override
	public void run()
	{
		BuiltinBloodTiers.values().forEach(this::add);
	}
}

package net.swedz.dreadful_abominations.datagen.server;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.datagen.server.provider.BloodTierDatagenProvider;
import net.swedz.dreadful_abominations.datagen.server.provider.BloodTierTagDatagenProvider;
import net.swedz.dreadful_abominations.datagen.server.provider.DamageTypeTagDatagenProvider;
import net.swedz.dreadful_abominations.datagen.server.provider.EntityTypeTagDatagenProvider;
import net.swedz.dreadful_abominations.datagen.server.provider.ItemTagDatagenProvider;

import java.util.function.Function;

public final class DatagenDelegatorServer
{
	public static void configure(GatherDataEvent event)
	{
		event.createDatapackRegistryObjects(new RegistrySetBuilder()
				.add(BloodTier.KEY, (context) -> new BloodTierDatagenProvider(context).run()));
		
		add(event, DamageTypeTagDatagenProvider::new);
		add(event, ItemTagDatagenProvider::new);
		add(event, EntityTypeTagDatagenProvider::new);
		add(event, BloodTierTagDatagenProvider::new);
	}
	
	private static void add(GatherDataEvent event, Function<GatherDataEvent, DataProvider> providerCreator)
	{
		event.getGenerator().addProvider(event.includeClient(), providerCreator.apply(event));
	}
}

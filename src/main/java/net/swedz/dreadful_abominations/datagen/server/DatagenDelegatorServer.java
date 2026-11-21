package net.swedz.dreadful_abominations.datagen.server;

import net.minecraft.data.DataProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.datagen.server.provider.DamageTypeTagDatagenProvider;
import net.swedz.dreadful_abominations.datagen.server.provider.ItemTagDatagenProvider;

import java.util.function.Function;

public final class DatagenDelegatorServer
{
	public static void configure(GatherDataEvent event)
	{
		add(event, DamageTypeTagDatagenProvider::new);
		add(event, ItemTagDatagenProvider::new);
	}
	
	private static void add(GatherDataEvent event, Function<GatherDataEvent, DataProvider> providerCreator)
	{
		event.getGenerator().addProvider(event.includeClient(), providerCreator.apply(event));
	}
}

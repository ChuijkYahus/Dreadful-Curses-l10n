package net.swedz.dreadful_abominations.datagen;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.datagen.client.DatagenDelegatorClient;
import net.swedz.dreadful_abominations.datagen.server.DatagenDelegatorServer;

@EventBusSubscriber(modid = DreadfulAbominations.ID)
public final class DatagenDelegator
{
	@SubscribeEvent
	private static void gatherData(GatherDataEvent event)
	{
		DatagenDelegatorServer.configure(event);
		DatagenDelegatorClient.configure(event);
	}
}

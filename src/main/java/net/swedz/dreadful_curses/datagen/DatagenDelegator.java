package net.swedz.dreadful_curses.datagen;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.datagen.client.DatagenDelegatorClient;
import net.swedz.dreadful_curses.datagen.server.DatagenDelegatorServer;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class DatagenDelegator
{
	@SubscribeEvent
	private static void gatherData(GatherDataEvent event)
	{
		DatagenDelegatorServer.configure(event);
		DatagenDelegatorClient.configure(event);
	}
}

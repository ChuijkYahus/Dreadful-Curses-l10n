package net.swedz.dreadful_abominations;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = DreadfulAbominations.ID, dist = Dist.CLIENT)
public final class DAClient
{
	public DAClient(IEventBus bus, ModContainer container)
	{
		DAKeybinds.init(bus);
		
		NeoForge.EVENT_BUS.addListener(
				ClientTickEvent.Post.class,
				(event) ->
				{
					for(var keybind : DAKeybinds.Registry.getMappings())
					{
						while(keybind.holder().get().consumeClick())
						{
							keybind.action().run();
						}
					}
				}
		);
	}
}

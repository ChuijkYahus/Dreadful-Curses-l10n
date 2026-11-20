package net.swedz.dreadful_abominations;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(DreadfulAbominations.ID)
public final class DreadfulAbominations
{
	public static final String ID   = "dreadful_abominations";
	public static final String NAME = "Malum: Dreadful Abominations";
	
	public static ResourceLocation id(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(ID, path);
	}
	
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	
	public DreadfulAbominations(IEventBus bus, ModContainer container)
	{
	}
}

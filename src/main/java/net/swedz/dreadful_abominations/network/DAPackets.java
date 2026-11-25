package net.swedz.dreadful_abominations.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.network.packet.SetEyesOfTheNightPacket;
import net.swedz.dreadful_abominations.network.packet.SetTransformationStatePacket;
import net.swedz.tesseract.neoforge.packet.PacketRegistry;

public final class DAPackets
{
	private static final PacketRegistry<DACustomPacket> REGISTRY = PacketRegistry.create(DreadfulAbominations.ID);
	
	public static CustomPacketPayload.Type<DACustomPacket> getType(Class<? extends DACustomPacket> packetClass)
	{
		return REGISTRY.getType(packetClass);
	}
	
	static
	{
		create("set_eyes_of_the_night", SetEyesOfTheNightPacket.class, SetEyesOfTheNightPacket.STREAM_CODEC);
		create("set_transformation", SetTransformationStatePacket.class, SetTransformationStatePacket.STREAM_CODEC);
	}
	
	private static <P extends DACustomPacket> void create(String id, Class<P> packetClass, StreamCodec<? super RegistryFriendlyByteBuf, P> packetCodec)
	{
		REGISTRY.create(id, packetClass, packetCodec);
	}
	
	public static void init(IEventBus bus)
	{
		bus.addListener(RegisterPayloadHandlersEvent.class, REGISTRY::registerAll);
	}
}

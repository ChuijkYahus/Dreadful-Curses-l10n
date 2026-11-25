package net.swedz.dreadful_abominations.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.geas.TransformationGeas;
import net.swedz.dreadful_abominations.network.DACustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record SetTransformationStatePacket(
		boolean state
) implements DACustomPacket
{
	public static final StreamCodec<ByteBuf, SetTransformationStatePacket> STREAM_CODEC = ByteBufCodecs.BOOL
			.map(
					SetTransformationStatePacket::new,
					SetTransformationStatePacket::state
			);
	
	@Override
	public void handle(PacketContext context)
	{
		context.assertServerbound();
		
		var player = context.getPlayer();
		var geas = TransformationGeas.getTransformationOf(player);
		if(geas != null)
		{
			if(state)
			{
				var entityType = geas.getTransformationEntityType();
				var entityTypeId = BuiltInRegistries.ENTITY_TYPE.getResourceKey(entityType).orElseThrow();
				player.setData(DAAttachments.TRANSFORMATION, entityTypeId);
			}
			else
			{
				player.removeData(DAAttachments.TRANSFORMATION);
			}
			geas.onTransform(player, state);
		}
	}
}

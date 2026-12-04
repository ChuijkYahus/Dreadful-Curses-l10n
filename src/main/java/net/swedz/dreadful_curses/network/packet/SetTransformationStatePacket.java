package net.swedz.dreadful_curses.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import net.swedz.dreadful_curses.network.DreadfulCustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record SetTransformationStatePacket(
		boolean state
) implements DreadfulCustomPacket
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
		var geas = CursedGeasHelper.getGeasOf(player, TransformationGeas.class);
		if(geas != null)
		{
			TransformationGeas.tryTransformation(geas, player, state);
		}
	}
}

package net.swedz.dreadful_abominations.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.geas.vampirism.VampirismGeas;
import net.swedz.dreadful_abominations.network.DACustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record SetEyesOfTheNightPacket(
		boolean state
) implements DACustomPacket
{
	public static final StreamCodec<ByteBuf, SetEyesOfTheNightPacket> STREAM_CODEC = ByteBufCodecs.BOOL
			.map(
					SetEyesOfTheNightPacket::new,
					SetEyesOfTheNightPacket::state
			);
	
	@Override
	public void handle(PacketContext context)
	{
		context.assertServerbound();
		
		var player = context.getPlayer();
		if(VampirismGeas.isVampire(player))
		{
			player.setData(DAAttachments.EYES_OF_THE_NIGHT, state);
		}
	}
}

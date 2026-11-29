package net.swedz.dreadful_curses.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import net.swedz.dreadful_curses.network.DreadfulCustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record TransformationEffectPacket(
		int entityId,
		boolean state
) implements DreadfulCustomPacket
{
	public static final StreamCodec<ByteBuf, TransformationEffectPacket> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.VAR_INT,
			TransformationEffectPacket::entityId,
			ByteBufCodecs.BOOL,
			TransformationEffectPacket::state,
			TransformationEffectPacket::new
	);
	
	@Override
	public void handle(PacketContext context)
	{
		context.assertClientbound();
		
		var level = context.getPlayer().level();
		var random = level.random;
		var entity = level.getEntity(entityId);
		
		if(entity instanceof LivingEntity livingEntity)
		{
			var geas = CursedGeasHelper.getGeasOf(livingEntity, TransformationGeas.class);
			if(geas != null)
			{
				geas.onTransformEffect(livingEntity, state);
			}
		}
	}
}

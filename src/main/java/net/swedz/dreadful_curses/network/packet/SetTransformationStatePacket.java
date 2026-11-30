package net.swedz.dreadful_curses.network.packet;

import com.sammy.malum.core.systems.geas.GeasEffect;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Unit;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import net.swedz.dreadful_curses.network.DreadfulCustomPacket;
import net.swedz.tesseract.neoforge.cooldown.PlayerCooldowns;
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
			if(PlayerCooldowns.isOnCooldown(player, TransformationGeas.COOLDOWN_KEY))
			{
				return;
			}
			if(state)
			{
				player.setData(DreadfulAttachments.TRANSFORMATION, Unit.INSTANCE);
			}
			else
			{
				player.removeData(DreadfulAttachments.TRANSFORMATION);
			}
			PlayerCooldowns.add(player, TransformationGeas.COOLDOWN_KEY, geas.getTransformationCooldown());
			if(geas instanceof GeasEffect effect)
			{
				effect.setDirty();
				effect.updateAttributes(player);
				player.refreshDimensions();
				player.setBoundingBox(player.getDimensions(player.getPose()).makeBoundingBox(player.position()));
			}
			geas.onTransform(player, state);
		}
	}
}

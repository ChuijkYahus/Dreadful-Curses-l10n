package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public final class FakeCreeperHallucination implements Hallucination
{
	@Override
	public void start(
			ServerLevel level,
			ServerPlayer player
	)
	{
		var behindPosition = BlockPos.containing(
				player.position()
						.subtract(player
								.calculateViewVector(0, player.getYRot())
								.multiply(2, 2, 2))
		);
		
		Hallucination.playSound(
				player,
				behindPosition,
				SoundEvents.CREEPER_PRIMED,
				SoundSource.HOSTILE,
				1,
				0.5f
		);
	}
}

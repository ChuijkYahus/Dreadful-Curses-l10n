package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public final class FakeWitherHallucination implements Hallucination
{
	@Override
	public void start(
			ServerLevel level,
			ServerPlayer player
	)
	{
		Hallucination.playSound(
				player,
				player.position(),
				SoundEvents.WITHER_SPAWN,
				SoundSource.HOSTILE,
				1,
				1
		);
	}
}

package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class SpontaneousCombustionHallucination implements Hallucination
{
	@Override
	public void start(
			ServerLevel level,
			ServerPlayer player
	)
	{
		player.igniteForSeconds(20);
	}
}

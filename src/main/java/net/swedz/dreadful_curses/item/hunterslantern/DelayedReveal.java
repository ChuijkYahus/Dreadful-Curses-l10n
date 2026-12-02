package net.swedz.dreadful_curses.item.hunterslantern;

import java.util.UUID;

public final class DelayedReveal
{
	private final UUID   caster;
	private final double delta;
	private final int    endTick;
	
	public DelayedReveal(
			UUID caster,
			double delta,
			int endTick
	)
	{
		this.caster = caster;
		this.delta = delta;
		this.endTick = endTick;
	}
	
	public UUID caster()
	{
		return caster;
	}
	
	public double delta()
	{
		return delta;
	}
	
	public boolean shouldEnd(int tickCount)
	{
		return tickCount >= endTick;
	}
}

package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.swedz.dreadful_curses.DreadfulSounds;

public final class HeartbeatHallucination implements Hallucination
{
	private int ticks;
	
	@Override
	public void start(
			ServerLevel level,
			ServerPlayer player
	)
	{
		Hallucination.playSound(
				player,
				player.getEyePosition(),
				DreadfulSounds.LINGERING_CURSE_HEARTBEAT.get(),
				SoundSource.PLAYERS,
				1,
				1
		);
		
		player.addEffect(new MobEffectInstance(
				MobEffects.CONFUSION,
				8 * 20,
				3
		));
	}
	
	@Override
	public boolean tick(
			ServerLevel level,
			ServerPlayer player
	)
	{
		ticks++;
		if(ticks % 20 == 0)
		{
			Hallucination.playSound(
					player,
					player.getEyePosition(),
					DreadfulSounds.LINGERING_CURSE_HEARTBEAT.get(),
					SoundSource.PLAYERS,
					1,
					1
			);
		}
		return ticks < 3 * 20;
	}
}

package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.swedz.dreadful_curses.DreadfulSounds;

public final class StarvingHallucination implements Hallucination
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
				DreadfulSounds.LINGERING_CURSE_STARVATION.get(),
				SoundSource.PLAYERS,
				1,
				1
		);
		
		player.addEffect(new MobEffectInstance(
				MobEffects.HUNGER,
				5 * 60 * 20,
				3
		));
	}
}

package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class FakeWardenHallucination implements Hallucination
{
	private BlockPos behindPosition;
	
	private int ticks;
	
	@Override
	public void start(
			ServerLevel level,
			ServerPlayer player
	)
	{
		behindPosition = BlockPos.containing(
				player.position()
						.subtract(player
								.calculateViewVector(0, player.getYRot())
								.multiply(15, 15, 15))
		);
		
		Hallucination.playSound(
				player,
				behindPosition,
				SoundEvents.SCULK_SHRIEKER_SHRIEK,
				SoundSource.BLOCKS,
				2,
				0.6f + level.random.nextFloat() * 0.4f
		);
		
		player.addEffect(new MobEffectInstance(
				MobEffects.DARKNESS,
				13 * 20,
				0,
				false,
				false
		));
	}
	
	@Override
	public boolean tick(
			ServerLevel level,
			ServerPlayer player
	)
	{
		if(++ticks >= 4.5f * 20)
		{
			Hallucination.playSound(
					player,
					behindPosition,
					SoundEvents.WARDEN_EMERGE,
					SoundSource.HOSTILE,
					5,
					1
			);
			return false;
		}
		return true;
	}
}

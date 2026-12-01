package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;

public final class VexesHallucination implements Hallucination
{
	@Override
	public void start(
			ServerLevel level,
			ServerPlayer player
	)
	{
		Hallucination.playSound(
				player,
				player.blockPosition().above(3),
				SoundEvents.VEX_CHARGE,
				SoundSource.HOSTILE,
				1,
				1
		);
		
		int amount = level.random.nextIntBetweenInclusive(2, 3);
		for(int index = 0; index < amount; index++)
		{
			Hallucination.spawnHallucinatedEntity(
					level,
					player,
					EntityType.VEX,
					BlockPos.randomInCube(player.getRandom(), 1, player.blockPosition(), 20).iterator().next()
			);
		}
	}
}

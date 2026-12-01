package net.swedz.dreadful_curses.lingeringcurse.hallucination;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.tesseract.neoforge.visibility.EntityVisibility;

public interface Hallucination
{
	@SuppressWarnings("deprecation")
	static void playSound(
			ServerPlayer player,
			Vec3 pos,
			SoundEvent sound,
			SoundSource category,
			float volume,
			float pitch
	)
	{
		player.connection.send(new ClientboundSoundPacket(
				BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound),
				category,
				pos.x(),
				pos.y(),
				pos.z(),
				volume,
				pitch,
				player.level().threadSafeRandom.nextLong()
		));
	}
	
	static void playSound(
			ServerPlayer player,
			BlockPos pos,
			SoundEvent sound,
			SoundSource category,
			float volume,
			float pitch
	)
	{
		playSound(player, pos.getCenter(), sound, category, volume, pitch);
	}
	
	@SuppressWarnings({"deprecation", "OverrideOnly"})
	static void spawnHallucinatedEntity(
			ServerLevel level,
			ServerPlayer target,
			EntityType<?> type,
			BlockPos pos
	)
	{
		var entity = type.create(level);
		if(entity == null)
		{
			return;
		}
		entity.moveTo(pos.getBottomCenter(), Mth.wrapDegrees(level.random.nextFloat() * 360f), 0f);
		
		entity.setData(DreadfulAttachments.HALLUCINATED_BY, target.getUUID());
		EntityVisibility.setVisibleByDefault(entity, false);
		if(target instanceof Player targetPlayer)
		{
			EntityVisibility.setVisibilityFor(entity, targetPlayer, true);
		}
		
		if(entity instanceof Mob mob)
		{
			mob.yHeadRot = entity.getYRot();
			mob.yBodyRot = entity.getYRot();
			mob.setTarget(target);
			mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null);
			if(mob.isSpawnCancelled())
			{
				entity.discard();
				return;
			}
			mob.playAmbientSound();
		}
		
		level.addFreshEntityWithPassengers(entity);
	}
	
	void start(
			ServerLevel level,
			ServerPlayer player
	);
	
	default boolean tick(
			ServerLevel level,
			ServerPlayer player
	)
	{
		return false;
	}
	
	default void end(
			ServerLevel level,
			ServerPlayer player
	)
	{
	}
}

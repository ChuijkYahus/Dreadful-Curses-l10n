package net.swedz.dreadful_curses.client.sound;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulSounds;

public final class UsingHuntersLanternSoundInstance extends AbstractTickableSoundInstance
{
	private final LivingEntity entity;
	
	public UsingHuntersLanternSoundInstance(LivingEntity entity)
	{
		super(
				DreadfulSounds.HUNTERS_LANTERN_USING.get(),
				SoundSource.PLAYERS,
				SoundInstance.createUnseededRandom()
		);
		
		this.entity = entity;
	}
	
	@Override
	public boolean canPlaySound()
	{
		return !entity.isSilent();
	}
	
	@Override
	public void tick()
	{
		if(entity.isRemoved() ||
		   !entity.hasData(DreadfulAttachments.USING_HUNTERS_LANTERN))
		{
			this.stop();
			return;
		}
		
		x = entity.getX();
		y = entity.getY();
		z = entity.getZ();
	}
}

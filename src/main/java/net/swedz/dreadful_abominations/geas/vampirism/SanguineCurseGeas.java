package net.swedz.dreadful_abominations.geas.vampirism;

import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_abominations.DAGeasa;

public final class SanguineCurseGeas extends VampirismGeas
{
	public SanguineCurseGeas()
	{
		super(DAGeasa.SANGUINE_CURSE.get());
	}
	
	@Override
	public boolean usesDarkVision()
	{
		return true;
	}
	
	@Override
	protected float getLifeStealScale()
	{
		return 0.15f;
	}
	
	@Override
	protected float getLifeFeedScale()
	{
		return 0.05f;
	}
	
	@Override
	protected boolean burnsInSunlight(LivingEntity entity)
	{
		return true;
	}
}

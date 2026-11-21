package net.swedz.dreadful_abominations.geas.vampirism;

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
	public float getBiteDamage()
	{
		return 4;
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
}

package net.swedz.dreadful_curses.geas.vampirism;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulGeasa;

import java.awt.Color;

public final class SanguineCurseGeas extends VampirismGeas
{
	public SanguineCurseGeas()
	{
		super(DreadfulGeasa.SANGUINE_CURSE.get());
	}
	
	@Override
	public boolean canSwear(LivingEntity entity)
	{
		return !GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.UMBRAL_CURSE);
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
	
	@Override
	public Color getPrimaryColor()
	{
		return Color.WHITE;
	}
	
	@Override
	public Color getSecondaryColor()
	{
		return null;
	}
	
	@Override
	public Color getParticlesPrimaryColor()
	{
		return Color.RED;
	}
	
	@Override
	public Color getParticlesSecondaryColor()
	{
		return Color.BLACK;
	}
}

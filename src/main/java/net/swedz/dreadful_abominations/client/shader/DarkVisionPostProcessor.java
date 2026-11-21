package net.swedz.dreadful_abominations.client.shader;

import net.minecraft.resources.ResourceLocation;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.client.EyesOfTheNightHandler;
import org.joml.Matrix4f;
import team.lodestar.lodestone.systems.postprocess.PostProcessor;

public final class DarkVisionPostProcessor extends PostProcessor
{
	public static final DarkVisionPostProcessor INSTANCE = new DarkVisionPostProcessor();
	
	static
	{
		INSTANCE.setActive(false);
	}
	
	@Override
	public ResourceLocation getPostChainLocation()
	{
		return DreadfulAbominations.id("dark_vision");
	}
	
	@Override
	public void beforeProcess(Matrix4f viewModelStack)
	{
		if(effects != null)
		{
			float progress = EyesOfTheNightHandler.getShaderProgress();
			for(var effect : effects)
			{
				effect.safeGetUniform("Progress").set(progress);
			}
		}
	}
	
	@Override
	public void afterProcess()
	{
	}
}

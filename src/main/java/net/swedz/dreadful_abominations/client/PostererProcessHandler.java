package net.swedz.dreadful_abominations.client;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import team.lodestar.lodestone.systems.postprocess.PostProcessHandler;
import team.lodestar.lodestone.systems.postprocess.PostProcessor;

import java.util.ArrayList;
import java.util.List;

/// Based on Lodestone's {@link PostProcessHandler} but renders the post processors immediately before the GUI. This
/// makes it so that the player's first person hand is also affected by the post processor.
@EventBusSubscriber(modid = DreadfulAbominations.ID, value = Dist.CLIENT)
public final class PostererProcessHandler
{
	private static final List<PostProcessor> instances = new ArrayList<>();
	
	private static boolean didCopyDepth = false;
	
	public static void addInstance(PostProcessor instance)
	{
		instances.add(instance);
	}
	
	public static void render()
	{
		instances.forEach(PostProcessor::applyPostProcess);
		Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
	}
	
	public static void copyDepthBuffer()
	{
		if(didCopyDepth)
		{
			return;
		}
		instances.forEach(PostProcessor::copyDepthBuffer);
		didCopyDepth = true;
	}
	
	public static void resize(int width, int height)
	{
		instances.forEach((processor) -> processor.resize(width, height));
	}
	
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onWorldRenderLast(RenderGuiEvent.Pre event)
	{
		copyDepthBuffer();
		render();
		didCopyDepth = false;
	}
}
package net.swedz.dreadful_abominations.mixin.minecraft;

import net.minecraft.client.renderer.GameRenderer;
import net.swedz.dreadful_abominations.client.PostererProcessHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin
{
	@Inject(
			method = "resize",
			at = @At("HEAD")
	)
	public void resize(
			int width,
			int height,
			CallbackInfo callback
	)
	{
		PostererProcessHandler.resize(width, height);
	}
}

package net.swedz.dreadful_abominations.mixin.minecraft;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.LightTexture;
import net.swedz.dreadful_abominations.client.EyesOfTheNightHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LightTexture.class)
public class DarkVisionBrightnessMixin
{
	@ModifyVariable(
			method = "getBrightness",
			at = @At(
					value = "STORE",
					ordinal = 0
			),
			ordinal = 0
	)
	private static float modifyBrightness(
			float value,
			@Local(argsOnly = true) int lightLevel
	)
	{
		return EyesOfTheNightHandler.substituteLightLevel(lightLevel, value);
	}
}

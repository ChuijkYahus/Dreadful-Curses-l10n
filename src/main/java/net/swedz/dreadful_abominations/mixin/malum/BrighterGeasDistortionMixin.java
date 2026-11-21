package net.swedz.dreadful_abominations.mixin.malum;

import com.llamalad7.mixinextras.sugar.Local;
import com.sammy.malum.client.screen.codex.helper.CodexRenderHelper;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.swedz.dreadful_abominations.DAGeasa;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.awt.Color;

@Mixin(CodexRenderHelper.class)
public class BrighterGeasDistortionMixin
{
	@ModifyVariable(
			method = "renderGeasIcon(Lnet/minecraft/resources/ResourceLocation;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/sammy/malum/core/systems/geas/GeasEffectType;FFI)V",
			at = @At(
					value = "INVOKE",
					target = "Lteam/lodestar/lodestone/systems/rendering/VFXBuilders$ScreenVFXBuilder;setColor(Ljava/awt/Color;)Lteam/lodestar/lodestone/systems/rendering/VFXBuilders$ScreenVFXBuilder;",
					ordinal = 0
			),
			name = "mainColor"
	)
	private static Color modifyVariable(
			Color color,
			@Local(argsOnly = true) GeasEffectType type
	)
	{
		if(type.getHolder().is(DAGeasa.SANGUINE_CURSE.getKey()))
		{
			return Color.WHITE;
		}
		return color;
	}
}

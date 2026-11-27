package net.swedz.dreadful_abominations.mixin.malum;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.sammy.malum.client.renderer.item.GeasItemRenderer;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.resources.ResourceLocation;
import net.swedz.dreadful_abominations.client.MalumlikeRenderHelper;
import net.swedz.dreadful_abominations.geas.CustomColoredGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
		value = GeasItemRenderer.class,
		remap = false
)
public class CustomGeasDistortionMixin
{
	@WrapOperation(
			method = "lambda$renderByItem$0",
			at = @At(
					value = "INVOKE",
					target = "Lcom/sammy/malum/client/screen/codex/helper/CodexRenderHelper;renderGeasIcon(Lnet/minecraft/resources/ResourceLocation;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/sammy/malum/core/systems/geas/GeasEffectType;FF)V"
			)
	)
	private static void renderGeasIcon(
			ResourceLocation texture,
			PoseStack pose,
			GeasEffectType type,
			float x,
			float y,
			Operation<Void> original
	)
	{
		if(type.getDefaultInstance() instanceof CustomColoredGeas geas)
		{
			MalumlikeRenderHelper.renderGeasIcon(texture, pose, geas.getPrimaryColor(), geas.getSecondaryColor(), x, y);
		}
		else
		{
			original.call(texture, pose, type, x, y);
		}
	}
}

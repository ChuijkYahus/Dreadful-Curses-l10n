package net.swedz.dreadful_abominations.mixin.minecraft;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.swedz.dreadful_abominations.client.transform.EntityTransformationRenderer;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public abstract class PreventTransformedPlayerDecorationsRenderingMixin
{
	@Inject(
			method = "renderFlame",
			at = @At("HEAD"),
			cancellable = true
	)
	private void renderFlame(PoseStack poseStack, MultiBufferSource buffer, Entity entity, Quaternionf quaternion, CallbackInfo callback)
	{
		if(EntityTransformationRenderer.isFake(entity))
		{
			callback.cancel();
		}
	}
	
	@Inject(
			method = "renderHitbox",
			at = @At("HEAD"),
			cancellable = true
	)
	private static void renderHitbox(PoseStack poseStack, VertexConsumer buffer, Entity entity, float red, float green, float blue, float alpha, CallbackInfo callback)
	{
		if(EntityTransformationRenderer.isFake(entity))
		{
			callback.cancel();
		}
	}
	
	@Inject(
			method = "renderServerSideHitbox",
			at = @At("HEAD"),
			cancellable = true
	)
	private static void renderServerSideHitbox(PoseStack poseStack, Entity entity, MultiBufferSource bufferSource, CallbackInfo callback)
	{
		if(EntityTransformationRenderer.isFake(entity))
		{
			callback.cancel();
		}
	}
}

package net.swedz.dreadful_curses.mixin.minecraft.revealed;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.swedz.dreadful_curses.DreadfulAttachments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LevelRenderer.class)
public class RevealedNoCullingMixin
{
	@WrapOperation(
			method = "renderLevel",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/renderer/LevelRenderer;isSectionCompiled(Lnet/minecraft/core/BlockPos;)Z"
			)
	)
	private boolean canRenderEntity(
			LevelRenderer instance,
			BlockPos pos,
			Operation<Boolean> original,
			@Local Entity entity
	)
	{
		return original.call(instance, pos) ||
			   entity.hasData(DreadfulAttachments.REVEALED);
	}
}

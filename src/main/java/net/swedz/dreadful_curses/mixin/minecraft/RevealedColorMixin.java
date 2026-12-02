package net.swedz.dreadful_curses.mixin.minecraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.effect.RevealedEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LevelRenderer.class)
public class RevealedColorMixin
{
	@WrapOperation(
			method = "renderLevel",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/Entity;getTeamColor()I"
			)
	)
	private int getGlowingColor(
			Entity entity,
			Operation<Integer> original
	)
	{
		if(entity instanceof LivingEntity livingEntity &&
		   livingEntity.hasData(DreadfulAttachments.REVEALED))
		{
			return RevealedEffect.getColor(livingEntity);
		}
		return original.call(entity);
	}
}

package net.swedz.dreadful_curses.mixin.minecraft.revealed;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulAttachments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class RevealedGlowingMixin
{
	@Inject(
			method = "shouldEntityAppearGlowing",
			at = @At("HEAD"),
			cancellable = true
	)
	private void shouldEntityAppearGlowing(
			Entity entity,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		if(entity instanceof LivingEntity livingEntity &&
		   livingEntity.hasData(DreadfulAttachments.REVEALED))
		{
			callback.setReturnValue(true);
		}
	}
}

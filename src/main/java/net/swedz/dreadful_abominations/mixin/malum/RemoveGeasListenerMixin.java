package net.swedz.dreadful_abominations.mixin.malum;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.DAGeasa;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GeasEffectHandler.class)
public class RemoveGeasListenerMixin
{
	@Inject(
			method = "removeGeasEffect",
			at = @At("TAIL")
	)
	private static void removeGeasEffect(
			LivingEntity entity,
			GeasEffectType geas,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		if(callback.getReturnValue() &&
		   geas.getHolder().is(DAGeasa.SANGUINE_CURSE.getKey()))
		{
			entity.removeData(DAAttachments.EYES_OF_THE_NIGHT);
		}
	}
}

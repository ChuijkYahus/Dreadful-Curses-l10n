package net.swedz.dreadful_curses.mixin.malum;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
		value = GeasEffectHandler.class,
		remap = false
)
public class GeasRemoveMixin
{
	@Inject(
			method = "removeGeasEffect",
			at = @At("RETURN")
	)
	private static void removeGeasEffect(
			LivingEntity entity,
			GeasEffectType geasType,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		boolean removed = callback.getReturnValue();
		if(removed)
		{
			if(geasType.getDefaultInstance() instanceof ExtendedGeasEffect geasEffect)
			{
				geasEffect.remove(entity);
			}
		}
	}
}

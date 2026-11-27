package net.swedz.dreadful_abominations.mixin.malum;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.geas.TransformationGeas;
import net.swedz.dreadful_abominations.geas.vampirism.VampirismGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
		value = GeasEffectHandler.class,
		remap = false
)
public class RemoveGeasListenerMixin
{
	@Inject(
			method = "removeGeasEffect",
			at = @At("TAIL")
	)
	private static void removeGeasEffect(
			LivingEntity entity,
			GeasEffectType type,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		boolean removed = callback.getReturnValue();
		if(removed)
		{
			var geas = type.getDefaultInstance();
			if(geas instanceof VampirismGeas)
			{
				entity.removeData(DAAttachments.EYES_OF_THE_NIGHT);
			}
			if(geas instanceof TransformationGeas)
			{
				entity.removeData(DAAttachments.TRANSFORMATION);
			}
		}
	}
}

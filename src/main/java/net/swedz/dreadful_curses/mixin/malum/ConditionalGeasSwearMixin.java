package net.swedz.dreadful_curses.mixin.malum;

import com.sammy.malum.common.data.attachment.soul_data.GeasSoulData;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.geas.ConditionalGeas;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(
		value = GeasSoulData.class,
		remap = false
)
public class ConditionalGeasSwearMixin
{
	@Shadow
	@Final
	private List<GeasEffectType> geasEffectTypes;
	
	@Inject(
			method = "tryAddGeasEffect",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/util/Mth;ceil(D)I"
			),
			cancellable = true
	)
	private void canHasGeas(
			LivingEntity entity,
			GeasEffectType geasType,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		if(geasType.getDefaultInstance() instanceof ConditionalGeas geasEffect)
		{
			if(!geasEffect.canSwear(entity))
			{
				callback.setReturnValue(false);
			}
		}
	}
	
	@Inject(
			method = "tryAddGeasEffect",
			at = @At(
					value = "INVOKE",
					target = "Lcom/sammy/malum/common/data/attachment/soul_data/GeasSoulData;addGeasEffect(Lcom/sammy/malum/core/systems/geas/GeasEffectType;)Z"
			)
	)
	private void beforeSwear(
			LivingEntity entity,
			GeasEffectType geasType,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		if(!geasEffectTypes.contains(geasType) &&
		   geasType.getDefaultInstance() instanceof ConditionalGeas geasEffect)
		{
			geasEffect.beforeSwear(entity);
		}
	}
}

package net.swedz.dreadful_curses.mixin.malum;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import com.sammy.malum.common.block.curiosities.soul_brazier.SoulBrazierBlockEntity;
import com.sammy.malum.common.recipe.SoulBindingRecipe;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.effect.LingeringCurseEffect;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(
		value = SoulBrazierBlockEntity.class,
		remap = false
)
public class GeasForswearMixin
{
	@Shadow
	public SoulBindingRecipe recipe;
	
	@Definition(id = "removeGeasEffect", method = "Lcom/sammy/malum/core/handlers/GeasEffectHandler;removeGeasEffect(Lnet/minecraft/world/entity/LivingEntity;Lcom/sammy/malum/core/systems/geas/GeasEffectType;)Z")
	@Expression("? = removeGeasEffect(?, ?)")
	@Inject(
			method = "completeSoulBinding",
			at = @At(
					value = "MIXINEXTRAS:EXPRESSION",
					shift = At.Shift.AFTER
			)
	)
	private void forswear(
			ServerLevel level,
			List<LivingEntity> targets,
			CallbackInfo callback,
			@Local(name = "target") LivingEntity target,
			@Local(name = "success") boolean success
	)
	{
		if(success)
		{
			var geas = recipe.result.getDefaultInstance();
			
			if(geas instanceof ExtendedGeasEffect extendedGeas)
			{
				extendedGeas.afterForswear(target);
			}
			
			if(geas.type.is(DreadfulTags.Geasa.IS_CURSE))
			{
				LingeringCurseEffect.curse(target);
			}
		}
	}
}

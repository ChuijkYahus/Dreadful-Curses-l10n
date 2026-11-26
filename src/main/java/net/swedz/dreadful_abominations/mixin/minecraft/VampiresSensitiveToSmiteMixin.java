package net.swedz.dreadful_abominations.mixin.minecraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.EntityTypePredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_abominations.DAGeasa;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityPredicate.class)
public class VampiresSensitiveToSmiteMixin
{
	@WrapOperation(
			method = "matches(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/entity/Entity;)Z",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/advancements/critereon/EntityTypePredicate;matches(Lnet/minecraft/world/entity/EntityType;)Z"
			)
	)
	private boolean matchesEntityType(
			EntityTypePredicate instance,
			EntityType<?> type,
			Operation<Boolean> original,
			@Local(argsOnly = true) Entity entity
	)
	{
		if(instance.types() == BuiltInRegistries.ENTITY_TYPE.getOrCreateTag(EntityTypeTags.SENSITIVE_TO_SMITE) &&
		   entity instanceof LivingEntity livingEntity &&
		   GeasEffectHandler.hasGeasEffect(livingEntity, DAGeasa.LORD_OF_THE_NIGHT))
		{
			return true;
		}
		return original.call(instance, type);
	}
}

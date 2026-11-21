package net.swedz.dreadful_abominations.mixin.minecraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.geas.vampirism.VampirismGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public class NoFoodFromNonVampiricFoodsMixin
{
	@WrapOperation(
			method = "eat",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/food/FoodData;eat(Lnet/minecraft/world/food/FoodProperties;)V"
			)
	)
	private void preventFood(
			FoodData instance,
			FoodProperties foodProperties,
			Operation<Void> original,
			@Local(argsOnly = true) ItemStack stack
	)
	{
		if(VampirismGeas.isVampire((Player) (Object) this) &&
		   !stack.is(DATags.Items.VAMPIRE_FOODS))
		{
			return;
		}
		original.call(instance, foodProperties);
	}
}

package net.swedz.dreadful_curses.mixin.minecraft;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.swedz.dreadful_curses.geas.vampirism.UmbralCurseGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodData.class)
public class AccelerateHungerMixin
{
	@Shadow
	private int tickTimer;
	
	@Shadow
	private int foodLevel;
	
	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void accelerateHunger(Player player, CallbackInfo callback)
	{
		tickTimer += UmbralCurseGeas.accelerateHunger(player, foodLevel);
	}
}

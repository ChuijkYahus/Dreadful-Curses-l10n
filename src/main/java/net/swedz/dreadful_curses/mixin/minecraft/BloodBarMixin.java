package net.swedz.dreadful_curses.mixin.minecraft;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.geas.vampirism.VampirismGeas;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class BloodBarMixin
{
	@Shadow
	@Final
	private static ResourceLocation FOOD_EMPTY_HUNGER_SPRITE;
	@Shadow
	@Final
	private static ResourceLocation FOOD_HALF_HUNGER_SPRITE;
	@Shadow
	@Final
	private static ResourceLocation FOOD_FULL_HUNGER_SPRITE;
	
	@Shadow
	@Final
	private static ResourceLocation FOOD_EMPTY_SPRITE;
	@Shadow
	@Final
	private static ResourceLocation FOOD_HALF_SPRITE;
	@Shadow
	@Final
	private static ResourceLocation FOOD_FULL_SPRITE;
	
	@Inject(
			method = "renderFood",
			at = @At("HEAD")
	)
	private void preRenderFood(
			GuiGraphics graphics,
			Player player,
			int y,
			int x,
			CallbackInfo callback,
			@Share("isVampire") LocalBooleanRef isVampire
	)
	{
		isVampire.set(VampirismGeas.isVampire(player));
	}
	
	@ModifyArg(
			method = "renderFood",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite(Lnet/minecraft/resources/ResourceLocation;IIII)V"
			)
	)
	private ResourceLocation modifySprites(
			ResourceLocation original,
			@Share("isVampire") LocalBooleanRef isVampire
	)
	{
		if(isVampire.get())
		{
			// TODO appleskin support? we could potentially skip having to do that if we never give saturation and just
			//      increase amount of nutrition given
			if(original == FOOD_EMPTY_SPRITE)
			{
				return DreadfulCurses.id("hud/vampirism_food_empty");
			}
			else if(original == FOOD_EMPTY_HUNGER_SPRITE)
			{
				return DreadfulCurses.id("hud/vampirism_food_empty_hunger");
			}
			else if(original == FOOD_HALF_SPRITE)
			{
				return DreadfulCurses.id("hud/vampirism_food_half");
			}
			else if(original == FOOD_HALF_HUNGER_SPRITE)
			{
				return DreadfulCurses.id("hud/vampirism_food_half_hunger");
			}
			else if(original == FOOD_FULL_SPRITE)
			{
				return DreadfulCurses.id("hud/vampirism_food_full");
			}
			else if(original == FOOD_FULL_HUNGER_SPRITE)
			{
				return DreadfulCurses.id("hud/vampirism_food_full_hunger");
			}
		}
		return original;
	}
}

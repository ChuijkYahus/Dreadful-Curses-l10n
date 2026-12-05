package net.swedz.dreadful_curses.mixin.minecraft;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.DreadfulItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ThrownPotion.class)
public abstract class ShiftersBaneThrownPotionLingeringMixin extends ThrowableItemProjectile
{
	public ShiftersBaneThrownPotionLingeringMixin(
			EntityType<? extends ThrowableItemProjectile> entityType,
			Level level
	)
	{
		super(entityType, level);
	}
	
	@Inject(
			method = "isLingering",
			at = @At("HEAD"),
			cancellable = true
	)
	private void isLingering(CallbackInfoReturnable<Boolean> callback)
	{
		if(this.getItem().is(DreadfulItems.SHIFTERS_BANE_LINGERING_BOTTLE.asItem()))
		{
			callback.setReturnValue(true);
		}
	}
}

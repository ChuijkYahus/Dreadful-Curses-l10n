package net.swedz.dreadful_curses.mixin.malum;

import com.sammy.malum.common.item.GeasItem;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.client.MalumlikeRenderHelper;
import net.swedz.dreadful_curses.geas.CustomColoredGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import team.lodestar.lodestone.systems.particle.screen.ScreenParticleHolder;

@Mixin(
		value = GeasItem.class,
		remap = false
)
public class CustomGeasParticlesMixin
{
	@Inject(
			method = "spawnEarlyParticles",
			at = @At("HEAD"),
			cancellable = true
	)
	private void spawnEarlyParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			ItemStack stack,
			float x,
			float y,
			CallbackInfo callback
	)
	{
		var component = GeasEffectHandler.getStoredGeasEffect(stack);
		if(component.isPresent())
		{
			var geas = component.get().geasEffectType().getDefaultInstance();
			if(geas instanceof CustomColoredGeas coloredGeas)
			{
				var color = coloredGeas.getParticlesPrimaryColor();
				var endColor = coloredGeas.getParticlesSecondaryColor();
				if(color != null && endColor != null)
				{
					MalumlikeRenderHelper.spawnGeasItemScreenParticles(target, level, partialTick, color, endColor);
				}
				callback.cancel();
			}
		}
	}
	
	@Inject(
			method = "spawnLateParticles",
			at = @At("HEAD"),
			cancellable = true
	)
	private void spawnLateParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			ItemStack stack,
			float x,
			float y,
			CallbackInfo callback
	)
	{
		var component = GeasEffectHandler.getStoredGeasEffect(stack);
		if(component.isPresent())
		{
			var geas = component.get().geasEffectType().getDefaultInstance();
			if(geas instanceof CustomColoredGeas coloredGeas)
			{
				var color = coloredGeas.getParticlesPrimaryColor();
				var endColor = coloredGeas.getParticlesSecondaryColor();
				if(color != null && endColor != null)
				{
					MalumlikeRenderHelper.spawnSpiritShardScreenParticles(target, color, endColor);
				}
				callback.cancel();
			}
		}
	}
}

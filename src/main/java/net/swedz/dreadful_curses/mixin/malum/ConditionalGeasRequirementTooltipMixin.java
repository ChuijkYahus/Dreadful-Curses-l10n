package net.swedz.dreadful_curses.mixin.malum;

import com.llamalad7.mixinextras.sugar.Local;
import com.sammy.malum.common.data.component.GeasDataComponent;
import com.sammy.malum.common.item.GeasItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.swedz.dreadful_curses.geas.ConditionalGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(
		value = GeasItem.class,
		remap = false
)
public class ConditionalGeasRequirementTooltipMixin
{
	@Inject(
			method = "lambda$addGeasTooltip$3",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/network/chat/Component;empty()Lnet/minecraft/network/chat/MutableComponent;"
			)
	)
	private static void addGeasTooltip(
			ItemTooltipEvent event,
			ItemStack itemStack,
			GeasDataComponent component,
			CallbackInfo callback,
			@Local(name = "tooltipConsumer") Consumer<Component> tooltipConsumer
	)
	{
		if(component.geasEffectType().getDefaultInstance() instanceof ConditionalGeas geas)
		{
			geas.appendRequirementTooltip(tooltipConsumer);
		}
	}
}

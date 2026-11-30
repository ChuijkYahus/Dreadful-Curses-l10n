package net.swedz.dreadful_curses.mixin.malum;

import com.llamalad7.mixinextras.sugar.Local;
import com.sammy.malum.common.data.component.GeasDataComponent;
import com.sammy.malum.common.item.GeasItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(
		value = GeasItem.class,
		remap = false
)
public class GeasTooltipMixin
{
	@Inject(
			method = "lambda$addGeasTooltip$3",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/network/chat/Component;empty()Lnet/minecraft/network/chat/MutableComponent;"
			)
	)
	private static void appendRequirementTooltip(
			ItemTooltipEvent event,
			ItemStack itemStack,
			GeasDataComponent component,
			CallbackInfo callback,
			@Local(name = "tooltipConsumer") Consumer<Component> tooltipConsumer
	)
	{
		if(component.geasEffectType().getDefaultInstance() instanceof ExtendedGeasEffect geas)
		{
			geas.addEarlyTooltipComponent(tooltipConsumer);
		}
	}
	
	@Inject(
			method = "lambda$addGeasTooltip$3",
			at = @At(
					value = "INVOKE",
					target = "Lcom/sammy/malum/core/systems/geas/GeasEffect;addTooltipComponents(Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V",
					shift = At.Shift.AFTER
			)
	)
	private static void appendCurseForswornTooltip(
			ItemTooltipEvent event,
			ItemStack itemStack,
			GeasDataComponent component,
			CallbackInfo callback,
			@Local(name = "tooltipConsumer") Consumer<Component> tooltipConsumer
	)
	{
		if(component.geasEffectType().is(DreadfulTags.Geasa.IS_CURSE))
		{
			tooltipConsumer.accept(Component.empty());
			tooltipConsumer.accept(DreadfulCurses.text().effect().when().forsworn());
			tooltipConsumer.accept(DreadfulCurses.text().effect().negative().lingersOnYourSoul());
		}
		if(component.geasEffectType().getDefaultInstance() instanceof ExtendedGeasEffect geas)
		{
			geas.addLateTooltipComponent(tooltipConsumer);
		}
	}
}

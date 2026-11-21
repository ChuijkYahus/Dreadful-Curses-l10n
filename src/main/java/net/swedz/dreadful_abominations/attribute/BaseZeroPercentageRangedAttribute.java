package net.swedz.dreadful_abominations.attribute;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.item.TooltipFlag;

public final class BaseZeroPercentageRangedAttribute extends RangedAttribute
{
	public BaseZeroPercentageRangedAttribute(String descriptionId, double min, double max)
	{
		super(descriptionId, 0, min, max);
	}
	
	@Override
	public MutableComponent toComponent(AttributeModifier modifier, TooltipFlag flag)
	{
		var value = modifier.amount();
		var key = value > 0 ? "neoforge.modifier.plus" : "neoforge.modifier.take";
		var color = this.getStyle(value > 0);
		
		var descriptionText = Component.translatable(this.getDescriptionId());
		var valueText = Component.translatable("neoforge.value.percent", FORMAT.format(value * 100f));
		
		return Component.translatable(key, valueText, descriptionText).withStyle(color).append(this.getDebugInfo(modifier, flag));
	}
}

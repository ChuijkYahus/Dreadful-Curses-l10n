package net.swedz.dreadful_curses.attribute;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.item.TooltipFlag;

public final class PercentageRangedAttribute extends RangedAttribute
{
	private final ResourceLocation baseId;
	
	public PercentageRangedAttribute(
			String descriptionId,
			double base,
			double min,
			double max,
			ResourceLocation baseId
	)
	{
		super(descriptionId, base, min, max);
		this.baseId = baseId;
	}
	
	@Override
	public ResourceLocation getBaseId()
	{
		return baseId;
	}
	
	@Override
	public MutableComponent toValueComponent(AttributeModifier.Operation op, double value, TooltipFlag flag)
	{
		return Component.translatable("neoforge.value.percent", FORMAT.format(value * 100D));
	}
}

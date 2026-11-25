package net.swedz.dreadful_abominations.client.tooltip;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.swedz.dreadful_abominations.component.blood.BloodContainer;

public record BloodContainerTooltipData(
		BloodContainer container,
		int capacity
) implements TooltipComponent
{
}

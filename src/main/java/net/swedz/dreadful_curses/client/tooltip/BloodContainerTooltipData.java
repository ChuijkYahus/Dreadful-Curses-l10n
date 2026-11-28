package net.swedz.dreadful_curses.client.tooltip;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.swedz.dreadful_curses.component.blood.BloodContainer;

public record BloodContainerTooltipData(
		BloodContainer container,
		int capacity
) implements TooltipComponent
{
}

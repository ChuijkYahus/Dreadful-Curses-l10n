package net.swedz.dreadful_curses.item.shiftersbane;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.swedz.dreadful_curses.DreadfulMobEffects;

import java.util.List;
import java.util.Optional;

public final class ShiftersBaneArrowItem extends ArrowItem
{
	public ShiftersBaneArrowItem(Properties properties)
	{
		super(properties
				.component(
						DataComponents.POTION_CONTENTS,
						new PotionContents(
								Optional.empty(),
								Optional.empty(),
								List.of(
										new MobEffectInstance(
												DreadfulMobEffects.SHIFTERS_BANE,
												ShiftersBaneBottleItem.DURATION_ARROW
										)
								)
						)
				));
	}
	
	@Override
	public void appendHoverText(
			ItemStack stack,
			TooltipContext context,
			List<Component> lines,
			TooltipFlag flag
	)
	{
		var potionContents = stack.get(DataComponents.POTION_CONTENTS);
		if(potionContents != null)
		{
			potionContents.addPotionTooltip(lines::add, 1, context.tickRate());
		}
	}
}

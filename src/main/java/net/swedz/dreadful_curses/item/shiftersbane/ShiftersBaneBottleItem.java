package net.swedz.dreadful_curses.item.shiftersbane;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.DreadfulMobEffects;

import java.util.List;

public final class ShiftersBaneBottleItem extends Item
{
	public static final int DURATION_FULL      = 2 * 60 * 20;
	public static final int DURATION_LINGERING = DURATION_FULL / 4;
	public static final int DURATION_ARROW     = DURATION_FULL / 8;
	
	public ShiftersBaneBottleItem(Properties properties)
	{
		super(properties);
	}
	
	@Override
	public int getUseDuration(
			ItemStack stack,
			LivingEntity entity
	)
	{
		return 32;
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack)
	{
		return UseAnim.DRINK;
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(
			Level level,
			Player player,
			InteractionHand hand
	)
	{
		return ItemUtils.startUsingInstantly(level, player, hand);
	}
	
	@Override
	public ItemStack finishUsingItem(
			ItemStack stack,
			Level level,
			LivingEntity entity
	)
	{
		if(entity instanceof ServerPlayer player)
		{
			CriteriaTriggers.CONSUME_ITEM.trigger(player, stack);
			player.awardStat(Stats.ITEM_USED.get(this));
		}
		
		if(!level.isClientSide())
		{
			entity.addEffect(new MobEffectInstance(
					DreadfulMobEffects.SHIFTERS_BANE,
					DURATION_FULL
			));
		}
		
		stack.consume(1, entity);
		
		return stack;
	}
	
	@Override
	public void appendHoverText(
			ItemStack stack,
			TooltipContext context,
			List<Component> lines,
			TooltipFlag flag
	)
	{
		PotionContents.addPotionTooltip(
				List.of(new MobEffectInstance(
						DreadfulMobEffects.SHIFTERS_BANE,
						DURATION_FULL
				)),
				lines::add,
				1,
				context.tickRate()
		);
	}
}

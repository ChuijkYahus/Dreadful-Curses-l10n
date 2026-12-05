package net.swedz.dreadful_curses.item.shiftersbane;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.DreadfulMobEffects;

import java.util.List;

public final class ShiftersBaneArrowItem extends ArrowItem
{
	public ShiftersBaneArrowItem(Properties properties)
	{
		super(properties);
	}
	
	@Override
	public AbstractArrow createArrow(
			Level level,
			ItemStack ammo,
			LivingEntity shooter,
			ItemStack weapon
	)
	{
		var arrow = new Arrow(level, shooter, ammo.copyWithCount(1), weapon);
		arrow.addEffect(new MobEffectInstance(
				DreadfulMobEffects.SHIFTERS_BANE,
				ShiftersBaneBottleItem.DURATION_ARROW
		));
		return arrow;
	}
	
	@Override
	public Projectile asProjectile(
			Level level,
			Position pos,
			ItemStack stack,
			Direction direction
	)
	{
		var arrow = new Arrow(level, pos.x(), pos.y(), pos.z(), stack.copyWithCount(1), null);
		arrow.addEffect(new MobEffectInstance(
				DreadfulMobEffects.SHIFTERS_BANE,
				ShiftersBaneBottleItem.DURATION_ARROW
		));
		arrow.pickup = AbstractArrow.Pickup.ALLOWED;
		return arrow;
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
						ShiftersBaneBottleItem.DURATION_ARROW
				)),
				lines::add,
				1,
				context.tickRate()
		);
	}
}

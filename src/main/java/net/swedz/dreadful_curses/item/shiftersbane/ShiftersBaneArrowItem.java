package net.swedz.dreadful_curses.item.shiftersbane;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.DreadfulMobEffects;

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
				10 * 20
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
				10 * 20
		));
		arrow.pickup = AbstractArrow.Pickup.ALLOWED;
		return arrow;
	}
}

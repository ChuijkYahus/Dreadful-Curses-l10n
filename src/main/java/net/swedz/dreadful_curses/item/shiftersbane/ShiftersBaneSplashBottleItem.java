package net.swedz.dreadful_curses.item.shiftersbane;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.DreadfulMobEffects;

import java.util.List;
import java.util.Optional;

public final class ShiftersBaneSplashBottleItem extends Item implements ProjectileItem
{
	private final boolean lingering;
	
	public ShiftersBaneSplashBottleItem(
			Properties properties,
			boolean lingering
	)
	{
		super(properties
				.stacksTo(8));
		this.lingering = lingering;
	}
	
	private static ItemStack convertStackForPotion(ItemStack stack, boolean lingering)
	{
		var copy = stack.copyWithCount(1);
		copy.set(
				DataComponents.POTION_CONTENTS,
				new PotionContents(
						Optional.empty(),
						Optional.of(DreadfulMobEffects.SHIFTERS_BANE.get().getColor()),
						List.of(
								new MobEffectInstance(
										DreadfulMobEffects.SHIFTERS_BANE,
										lingering ? ShiftersBaneBottleItem.DURATION_LINGERING : ShiftersBaneBottleItem.DURATION_FULL
								)
						)
				)
		);
		return copy;
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(
			Level level,
			Player player,
			InteractionHand hand
	)
	{
		var stack = player.getItemInHand(hand);
		
		if(!level.isClientSide())
		{
			var thrownPotionEntity = new ThrownPotion(level, player);
			thrownPotionEntity.setItem(convertStackForPotion(stack, lingering));
			thrownPotionEntity.shootFromRotation(player, player.getXRot(), player.getYRot(), -20, 0.5f, 1);
			level.addFreshEntity(thrownPotionEntity);
		}
		
		player.awardStat(Stats.ITEM_USED.get(this));
		stack.consume(1, player);
		
		level.playSound(
				null,
				player.getX(),
				player.getY(),
				player.getZ(),
				SoundEvents.SPLASH_POTION_THROW,
				SoundSource.PLAYERS,
				0.5f,
				0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f)
		);
		
		return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
	}
	
	@Override
	public Projectile asProjectile(
			Level level,
			Position position,
			ItemStack stack,
			Direction direction
	)
	{
		var thrownPotionEntity = new ThrownPotion(level, position.x(), position.y(), position.z());
		thrownPotionEntity.setItem(convertStackForPotion(stack, lingering));
		return thrownPotionEntity;
	}
	
	@Override
	public ProjectileItem.DispenseConfig createDispenseConfig()
	{
		return DispenseConfig.builder()
				.uncertainty(DispenseConfig.DEFAULT.uncertainty() * 0.5f)
				.power(DispenseConfig.DEFAULT.power() * 1.25f)
				.build();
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
						lingering ? ShiftersBaneBottleItem.DURATION_LINGERING : ShiftersBaneBottleItem.DURATION_FULL
				)),
				lines::add,
				1,
				context.tickRate()
		);
	}
}

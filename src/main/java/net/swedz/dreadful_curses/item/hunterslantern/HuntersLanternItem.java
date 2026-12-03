package net.swedz.dreadful_curses.item.hunterslantern;

import com.google.common.collect.Sets;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.DreadfulSounds;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.proxy.DreadfulProxy;
import net.swedz.tesseract.neoforge.proxy.Proxies;

import java.util.Comparator;
import java.util.Set;
import java.util.UUID;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class HuntersLanternItem extends Item
{
	// TODO inventory particles and texture
	
	public HuntersLanternItem(Properties properties)
	{
		super(properties
				.stacksTo(1));
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(
			Level level,
			Player player,
			InteractionHand hand
	)
	{
		var stack = player.getItemInHand(hand);
		
		player.startUsingItem(hand);
		
		if(level.isClientSide())
		{
			player.setData(DreadfulAttachments.USING_HUNTERS_LANTERN, Unit.INSTANCE);
			
			Proxies.get(DreadfulProxy.class).startUseHuntersLanternSound(player);
		}
		
		return InteractionResultHolder.consume(stack);
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack)
	{
		return UseAnim.SPYGLASS;
	}
	
	@Override
	public int getUseDuration(
			ItemStack stack,
			LivingEntity entity
	)
	{
		return 40;
	}
	
	@Override
	public void releaseUsing(
			ItemStack stack,
			Level level,
			LivingEntity entity,
			int timeCharged
	)
	{
		level.playSound(
				null,
				entity.getX(),
				entity.getY(),
				entity.getZ(),
				DreadfulSounds.HUNTERS_LANTERN_INTERRUPTED.get(),
				SoundSource.PLAYERS,
				1,
				1
		);
		
		if(level.isClientSide())
		{
			entity.removeData(DreadfulAttachments.USING_HUNTERS_LANTERN);
		}
	}
	
	private double getRevealDistance(Player player)
	{
		// TODO scale up if monster hunter?
		return 32;
	}
	
	private static boolean canBeRevealed(LivingEntity entity)
	{
		return CursedGeasHelper.isMonstrous(entity);
	}
	
	private record NearbyEntity(
			LivingEntity entity,
			double distanceSquared
	)
	{
	}
	
	@Override
	public ItemStack finishUsingItem(
			ItemStack stack,
			Level level,
			LivingEntity entity
	)
	{
		if(level.isClientSide())
		{
			entity.removeData(DreadfulAttachments.USING_HUNTERS_LANTERN);
			
			Proxies.get(DreadfulProxy.class).finishUseHuntersLanternSound(entity);
		}
		
		if(entity instanceof Player player)
		{
			// TODO cooldown
			player.getCooldowns().addCooldown(stack.getItem(), 10 * 20);
			
			if(!level.isClientSide())
			{
				double maxDistance = this.getRevealDistance(player);
				var bounds = new AABB(player.blockPosition()).inflate(maxDistance);
				var entities = level.getEntitiesOfClass
								(
										LivingEntity.class,
										bounds,
										HuntersLanternItem::canBeRevealed
								)
						.stream()
						.map((target) -> new NearbyEntity(
								target,
								target.distanceToSqr(player)
						))
						.sorted(Comparator.comparingDouble(NearbyEntity::distanceSquared))
						.toList();
				double maxDistanceSquared = Mth.square(maxDistance);
				for(var entry : entities)
				{
					var target = entry.entity();
					var distanceSquared = entry.distanceSquared();
					double delta = distanceSquared / maxDistanceSquared;
					int delay = (int) Mth.lerp(delta, 0, 20);
					var data = new DelayedReveal(player.getUUID(), delta, target.tickCount + delay);
					target.setData(DreadfulAttachments.DELAYED_REVEAL, data);
				}
			}
		}
		return stack;
	}
	
	private static Set<UUID> HEARD_REVEAL_SOUND_THIS_TICK = Sets.newConcurrentHashSet();
	
	@SubscribeEvent(priority = EventPriority.HIGHEST)
	private static void onPreTick(LevelTickEvent.Pre event)
	{
		HEARD_REVEAL_SOUND_THIS_TICK.clear();
	}
	
	private static void revealEntity(
			ServerLevel level,
			LivingEntity entity,
			DelayedReveal data
	)
	{
		var caster = level.getEntity(data.caster());
		if(caster != null &&
		   HEARD_REVEAL_SOUND_THIS_TICK.add(caster.getUUID()))
		{
			level.playSound(
					null,
					caster.getX(),
					caster.getY(),
					caster.getZ(),
					DreadfulSounds.HUNTERS_LANTERN_REVEALED.get(),
					SoundSource.PLAYERS,
					1,
					(float) data.delta() + 0.5f
			);
		}
		
		// TODO duration?
		entity.addEffect(new MobEffectInstance(
				DreadfulMobEffects.REVEALED,
				10 * 20,
				0,
				false,
				false
		));
	}
	
	@SubscribeEvent
	private static void onEntityTick(EntityTickEvent.Pre event)
	{
		if(event.getEntity().level() instanceof ServerLevel level &&
		   event.getEntity() instanceof LivingEntity entity &&
		   entity.hasData(DreadfulAttachments.DELAYED_REVEAL))
		{
			var data = entity.getData(DreadfulAttachments.DELAYED_REVEAL);
			if(data.shouldEnd(entity.tickCount))
			{
				entity.removeData(DreadfulAttachments.DELAYED_REVEAL);
				revealEntity(level, entity, data);
			}
		}
	}
}

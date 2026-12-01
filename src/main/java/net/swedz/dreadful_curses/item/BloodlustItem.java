package net.swedz.dreadful_curses.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.AddAttributeTooltipsEvent;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingHealEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulAttributes;
import net.swedz.dreadful_curses.DreadfulComponents;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulItems;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.client.tooltip.BloodContainerTooltipData;
import net.swedz.dreadful_curses.component.blood.BloodContainer;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import team.lodestar.lodestone.handlers.ItemEventHandler;
import team.lodestar.lodestone.handlers.screenparticle.ParticleEmitterHandler;
import team.lodestar.lodestone.registry.common.LodestoneAttributes;
import team.lodestar.lodestone.registry.common.particle.LodestoneScreenParticleTypes;
import team.lodestar.lodestone.systems.easing.Easing;
import team.lodestar.lodestone.systems.particle.builder.ScreenParticleBuilder;
import team.lodestar.lodestone.systems.particle.data.GenericParticleData;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleData;
import team.lodestar.lodestone.systems.particle.data.spin.SpinParticleData;
import team.lodestar.lodestone.systems.particle.screen.ScreenParticleHolder;

import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static net.neoforged.neoforge.common.ItemAbilities.*;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class BloodlustItem extends TieredItem implements ParticleEmitterHandler.ItemParticleSupplier, ItemEventHandler.IEventResponder
{
	private static final Tier TIER = new SimpleTier(
			BlockTags.INCORRECT_FOR_IRON_TOOL,
			600,
			6,
			0,
			22,
			() -> Ingredient.of(Items.IRON_INGOT)
	);
	
	private static final List<ItemAbility> ABILITIES = List.of(SWORD_DIG);
	
	public BloodlustItem(Properties properties)
	{
		super(
				TIER,
				properties
						.stacksTo(1)
						.component(DreadfulComponents.BLOOD_CONTAINER_CAPACITY, 64)
		);
	}
	
	@SubscribeEvent
	private static void onCriticalHit(CriticalHitEvent event)
	{
		var player = event.getEntity();
		var stack = player.getMainHandItem();
		if(stack.is(DreadfulItems.BLOODLUST.asItem()))
		{
			if(event.getTarget() instanceof LivingEntity target &&
			   target.getHealth() <= target.getMaxHealth() / 2f)
			{
				event.setCriticalHit(true);
			}
			if(event.isCriticalHit())
			{
				event.setDamageMultiplier(2);
			}
		}
	}
	
	@Override
	public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack)
	{
		var attributes = ItemAttributeModifiers.builder()
				.add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
				.add(DreadfulAttributes.LIFE_STEAL, new AttributeModifier(DreadfulAttributes.BASE_LIFE_STEAL_ID, 0.1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
				.add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
		
		if(stack.has(DreadfulComponents.BLOOD_CONTAINER_CAPACITY))
		{
			int maxBlood = stack.get(DreadfulComponents.BLOOD_CONTAINER_CAPACITY);
			var bloodContainer = stack.get(DreadfulComponents.BLOOD_CONTAINER);
			if(bloodContainer != null)
			{
				var bloodTier = bloodContainer.tier().value();
				float fullness = bloodContainer.amount() / (float) maxBlood;
				double additionalDamage = bloodTier.damageAdditional() * fullness;
				attributes.add(LodestoneAttributes.MAGIC_DAMAGE, new AttributeModifier(DreadfulCurses.id("blood_additional_damage"), additionalDamage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
			}
		}
		
		return attributes.build();
	}
	
	private static Holder<BloodTier> getBloodTierOf(
			LivingEntity attacker,
			LivingEntity entity
	)
	{
		if(entity.getType().is(DreadfulTags.EntityTypes.BLOODLESS))
		{
			return null;
		}
		var registryAccess = entity.level().registryAccess();
		return registryAccess.lookupOrThrow(BloodTier.KEY)
				.listElements()
				.map((reference) -> (Holder<BloodTier>) reference)
				.sorted(Comparator.<Holder<BloodTier>, Float>comparing((tier) -> tier.value().damageAdditional()).reversed())
				.filter((tier) -> tier.value()
						.predicate()
						.matches(attacker, entity))
				.findFirst()
				.orElseGet(() -> BloodTier.getFallback(registryAccess));
	}
	
	private static boolean isSuitableForBlood(
			DamageSource damageSource,
			boolean physicalOnly
	)
	{
		if(!(damageSource.getDirectEntity() instanceof LivingEntity attacker))
		{
			return false;
		}
		if(!attacker.getMainHandItem().is(DreadfulItems.BLOODLUST.asItem()))
		{
			return false;
		}
		var damageType = damageSource.typeHolder();
		boolean isPlayerAttack = damageType.is(DamageTypes.PLAYER_ATTACK);
		boolean isMagic = damageType.is(DamageTypes.MAGIC);
		return physicalOnly ? isPlayerAttack : (isPlayerAttack || isMagic);
	}
	
	
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onPreDamageEntity(LivingDamageEvent.Pre event)
	{
		var target = event.getEntity();
		if(isSuitableForBlood(event.getSource(), false))
		{
			var attacker = (LivingEntity) event.getSource().getDirectEntity();
			var bloodTier = getBloodTierOf(attacker, target);
			if(bloodTier != null)
			{
				float total = target.getData(DreadfulAttachments.BLOOD_ACCUMULATED);
				float amount = Math.min(event.getNewDamage(), target.getHealth());
				target.setData(DreadfulAttachments.BLOOD_ACCUMULATED, total + amount);
			}
		}
	}
	
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onHealEntity(LivingHealEvent event)
	{
		var target = event.getEntity();
		if(target.hasData(DreadfulAttachments.BLOOD_ACCUMULATED))
		{
			float total = target.getData(DreadfulAttachments.BLOOD_ACCUMULATED);
			float amount = event.getAmount();
			float newTotal = total - amount;
			if(newTotal <= 0)
			{
				target.removeData(DreadfulAttachments.BLOOD_ACCUMULATED);
			}
			else
			{
				target.setData(DreadfulAttachments.BLOOD_ACCUMULATED, newTotal);
			}
		}
	}
	
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onKillEntity(LivingDeathEvent event)
	{
		var target = event.getEntity();
		if(target.hasData(DreadfulAttachments.BLOOD_ACCUMULATED) &&
		   isSuitableForBlood(event.getSource(), true))
		{
			var attacker = (LivingEntity) event.getSource().getDirectEntity();
			var bloodTier = getBloodTierOf(attacker, target);
			if(bloodTier != null)
			{
				var mainHand = attacker.getMainHandItem();
				float damage = target.getData(DreadfulAttachments.BLOOD_ACCUMULATED);
				int amount = Math.max(Math.round(damage / 5f), 1);
				if(BloodContainer.tryInsert(mainHand, bloodTier, amount) == 0)
				{
					var offHandItem = attacker.getOffhandItem();
					BloodContainer.tryInsert(offHandItem, bloodTier, amount);
				}
			}
		}
	}
	
	private static boolean extractFromDagger(
			ItemStack stackDagger,
			ItemStack stackBottle,
			SlotAccess slotBottle,
			Player player
	)
	{
		var tier = BloodContainer.getTierOf(stackDagger);
		int extracted = BloodContainer.tryExtract(stackDagger, stackBottle.getCount());
		if(extracted == 0)
		{
			return false;
		}
		stackBottle.shrink(extracted);
		var bottle = new ItemStack(DreadfulItems.BLOOD_BOTTLE, extracted);
		bottle.set(DreadfulComponents.BLOOD_TIER, tier);
		if(stackBottle.isEmpty())
		{
			slotBottle.set(bottle);
		}
		else if(!player.getInventory().add(bottle))
		{
			player.drop(bottle, false);
		}
		player.playSound(SoundEvents.BOTTLE_FILL, 0.8f, 0.8f + player.level().getRandom().nextFloat() * 0.4f);
		return true;
	}
	
	private static boolean insertIntoDagger(
			ItemStack stackDagger,
			ItemStack stackBottle,
			SlotAccess slotBottle,
			Player player
	)
	{
		var tier = BloodContainer.getTierOf(stackBottle);
		int inserted = BloodContainer.tryInsert(stackDagger, tier, stackBottle.getCount());
		if(inserted == 0)
		{
			return false;
		}
		stackBottle.shrink(inserted);
		var bottle = new ItemStack(Items.GLASS_BOTTLE, inserted);
		if(stackBottle.isEmpty())
		{
			slotBottle.set(bottle);
		}
		else if(!player.getInventory().add(bottle))
		{
			player.drop(bottle, false);
		}
		player.playSound(SoundEvents.BOTTLE_EMPTY, 0.8f, 0.8f + player.level().getRandom().nextFloat() * 0.4f);
		return true;
	}
	
	private static boolean handleClickOn(
			ClickAction action,
			ItemStack stackDagger,
			ItemStack stackBottle,
			SlotAccess slotBottle,
			Player player
	)
	{
		if(action == ClickAction.SECONDARY)
		{
			if(stackBottle.is(Items.GLASS_BOTTLE))
			{
				return extractFromDagger(stackDagger, stackBottle, slotBottle, player);
			}
			else if(stackBottle.is(DreadfulItems.BLOOD_BOTTLE.asItem()))
			{
				return insertIntoDagger(stackDagger, stackBottle, slotBottle, player);
			}
		}
		return false;
	}
	
	@Override
	public boolean overrideStackedOnOther(
			ItemStack stackDagger,
			Slot slotBottle,
			ClickAction action,
			Player player
	)
	{
		var stackBottle = slotBottle.getItem();
		return handleClickOn(action, stackDagger, stackBottle, SlotAccess.of(slotBottle::getItem, slotBottle::set), player);
	}
	
	@Override
	public boolean overrideOtherStackedOnMe(
			ItemStack stackDagger,
			ItemStack stackBottle,
			Slot slotDagger,
			ClickAction action,
			Player player,
			SlotAccess slotBottle
	)
	{
		return handleClickOn(action, stackDagger, stackBottle, slotBottle, player);
	}
	
	@Override
	public Optional<TooltipComponent> getTooltipImage(ItemStack stack)
	{
		if(!stack.has(DreadfulComponents.BLOOD_CONTAINER_CAPACITY))
		{
			return Optional.empty();
		}
		int capacity = stack.get(DreadfulComponents.BLOOD_CONTAINER_CAPACITY);
		var container = stack.get(DreadfulComponents.BLOOD_CONTAINER);
		if(container != null)
		{
			return Optional.of(new BloodContainerTooltipData(container, capacity));
		}
		return Optional.empty();
	}
	
	@Override
	public void modifyAttributeTooltipEvent(AddAttributeTooltipsEvent event)
	{
		event.addTooltipLines(DreadfulCurses.text().effect().base().halfHealthCrits());
		
		event.addTooltipLines(Component.empty());
		event.addTooltipLines(DreadfulCurses.text().effect().when().held());
		event.addTooltipLines(DreadfulCurses.text().effect().base().increaseDamageByContainedBlood());
	}
	
	@Override
	public void spawnEarlyParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			ItemStack stack,
			float x,
			float y
	)
	{
		var bloodContainer = stack.get(DreadfulComponents.BLOOD_CONTAINER);
		if(bloodContainer == null)
		{
			return;
		}
		var bloodTier = bloodContainer.tier();
		if(bloodTier.value().particles().isPresent())
		{
			var particles = bloodTier.value().particles().get();
			
			var color = new Color(particles.color());
			float alphaMultiplier = particles.alpha();
			double yOffset = -4;
			double xOffset = 3;
			float scale = 0.5f;
			float time = level.getGameTime() + partialTick;
			var spinDataBuilder = SpinParticleData.create(0, 1).setSpinOffset(0.025f * time % 6.28f).setEasing(Easing.EXPO_IN_OUT);
			ScreenParticleBuilder.create(LodestoneScreenParticleTypes.STAR, target)
					.setTransparencyData(GenericParticleData.create(0.08f * alphaMultiplier, 0f).setEasing(Easing.QUINTIC_IN).build())
					.setScaleData(GenericParticleData.create((float) (1.5f + Math.sin(time * 0.1f) * 0.125f) * scale, 0).build())
					.setColorData(ColorParticleData.create(color).setCoefficient(1.25f).build())
					.setLifetime(7)
					.setRandomOffset(0.05f)
					.setSpinData(spinDataBuilder.build())
					.spawnOnStack(xOffset, yOffset)
					.setScaleData(GenericParticleData.create((float) (1.4f - Math.sin(time * 0.075f) * 0.125f) * scale, 0).build())
					.setColorData(ColorParticleData.create(color).build())
					.setSpinData(spinDataBuilder.setSpinOffset(0.785f - 0.01f * time % 6.28f).build())
					.spawnOnStack(xOffset, yOffset);
		}
	}
	
	@Override
	public boolean canAttackBlock(
			BlockState state,
			Level level,
			BlockPos pos,
			Player player
	)
	{
		return !player.isCreative();
	}
	
	@Override
	public boolean hurtEnemy(
			ItemStack stack,
			LivingEntity target,
			LivingEntity attacker
	)
	{
		return true;
	}
	
	@Override
	public void postHurtEnemy(
			ItemStack stack,
			LivingEntity target,
			LivingEntity attacker
	)
	{
		stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
	}
	
	@Override
	public boolean canPerformAction(
			ItemStack stack,
			ItemAbility itemAbility
	)
	{
		return ABILITIES.contains(itemAbility);
	}
}

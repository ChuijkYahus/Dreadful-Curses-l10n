package net.swedz.dreadful_abominations.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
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
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.AddAttributeTooltipsEvent;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.swedz.dreadful_abominations.DAAttributes;
import net.swedz.dreadful_abominations.DAComponents;
import net.swedz.dreadful_abominations.DAItems;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.client.tooltip.BloodContainerTooltipData;
import net.swedz.dreadful_abominations.component.blood.BloodContainer;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.geas.MalumlikeTooltips;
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
import java.util.List;
import java.util.Optional;

import static net.neoforged.neoforge.common.ItemAbilities.*;

@EventBusSubscriber(modid = DreadfulAbominations.ID)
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
		super(TIER, properties.stacksTo(1));
	}
	
	@SubscribeEvent
	private static void calculateCrit(CriticalHitEvent event)
	{
		var player = event.getEntity();
		var stack = player.getMainHandItem();
		if(stack.is(DAItems.BLOODLUST.asItem()))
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
				.add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
				.add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.OFFHAND)
				.add(LodestoneAttributes.MAGIC_DAMAGE, new AttributeModifier(LodestoneAttributes.BASE_MAGIC_DAMAGE, 2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
				.add(LodestoneAttributes.MAGIC_DAMAGE, new AttributeModifier(LodestoneAttributes.BASE_MAGIC_DAMAGE, 1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.OFFHAND)
				.add(DAAttributes.LIFE_STEAL, new AttributeModifier(DAAttributes.BASE_LIFE_STEAL_ID, 0.1, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
		
		var bloodContainer = stack.get(DAComponents.BLOOD_CONTAINER);
		if(bloodContainer != null)
		{
			var bloodTier = bloodContainer.tier().value();
			float fullness = bloodContainer.amount() / (float) bloodContainer.max();
			double additionalDamage = bloodTier.damageAdditional() * fullness;
			attributes.add(LodestoneAttributes.MAGIC_DAMAGE, new AttributeModifier(DreadfulAbominations.id("blood_additional_damage"), additionalDamage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
			attributes.add(LodestoneAttributes.MAGIC_DAMAGE, new AttributeModifier(DreadfulAbominations.id("blood_additional_damage"), additionalDamage / 2D, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.OFFHAND);
		}
		
		return attributes.build();
	}
	
	private static Holder<BloodTier> getBloodTierOf(LivingEntity entity)
	{
		if(entity.getType().is(DATags.EntityTypes.BLOODLESS))
		{
			return null;
		}
		var registryAccess = entity.level().registryAccess();
		return registryAccess.lookupOrThrow(BloodTier.KEY)
				.listElements()
				.map((reference) -> (Holder<BloodTier>) reference)
				.filter((tier) -> tier.value()
						.includesTag()
						.map((tag) -> entity.getType().is(tag))
						.orElse(false))
				.findFirst()
				.orElseGet(() -> BloodTier.getFallback(registryAccess));
	}
	
	private static boolean tryInsertBlood(ItemStack stack, Holder<BloodTier> tier, int amount)
	{
		var bloodContainer = stack.get(DAComponents.BLOOD_CONTAINER);
		if(bloodContainer == null)
		{
			stack.set(DAComponents.BLOOD_CONTAINER, new BloodContainer(tier, 64, amount));
			return true;
		}
		else if(!bloodContainer.tier().is(tier.getKey()))
		{
			return false;
		}
		
		var newBloodContainer = bloodContainer.insert(amount);
		if(newBloodContainer == bloodContainer)
		{
			return false;
		}
		stack.set(DAComponents.BLOOD_CONTAINER, newBloodContainer);
		return true;
	}
	
	@SubscribeEvent
	private static void onPostDamageEntity(LivingDamageEvent.Post event)
	{
		var target = event.getEntity();
		if(event.getSource().getDirectEntity() instanceof LivingEntity attacker)
		{
			var stack = attacker.getMainHandItem();
			if(stack.is(DAItems.BLOODLUST.asItem()))
			{
				var bloodTier = getBloodTierOf(target);
				if(bloodTier != null)
				{
					int amount = Math.max(Math.round(event.getNewDamage() / 4f), 1);
					if(!tryInsertBlood(stack, bloodTier, amount))
					{
						var offHandItem = attacker.getOffhandItem();
						tryInsertBlood(offHandItem, bloodTier, amount);
					}
				}
			}
		}
	}
	
	@Override
	public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction action, Player player)
	{
		// TODO put blood into bottles
		return false;
	}
	
	@Override
	public boolean overrideOtherStackedOnMe(ItemStack stack, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess access)
	{
		// TODO put blood into bottles
		return false;
	}
	
	@Override
	public Optional<TooltipComponent> getTooltipImage(ItemStack stack)
	{
		var bloodContainer = stack.get(DAComponents.BLOOD_CONTAINER);
		if(bloodContainer != null)
		{
			return Optional.of(new BloodContainerTooltipData(bloodContainer));
		}
		return super.getTooltipImage(stack);
	}
	
	@Override
	public void modifyAttributeTooltipEvent(AddAttributeTooltipsEvent event)
	{
		event.addTooltipLines(Component.empty());
		event.addTooltipLines(Component.translatable("item.modifiers.hand").withStyle(ChatFormatting.GRAY));
		event.addTooltipLines(MalumlikeTooltips.baseEffect(DreadfulAbominations.text().effect().increaseDamageByContainedBlood()));
		event.addTooltipLines(MalumlikeTooltips.baseEffect(DreadfulAbominations.text().effect().halfHealthCrits()));
	}
	
	@Override
	public void spawnEarlyParticles(ScreenParticleHolder target, Level level, float partialTick, ItemStack stack, float x, float y)
	{
		var bloodContainer = stack.get(DAComponents.BLOOD_CONTAINER);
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
	public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player)
	{
		return !player.isCreative();
	}
	
	@Override
	public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker)
	{
		return true;
	}
	
	@Override
	public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker)
	{
		stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
	}
	
	@Override
	public boolean canPerformAction(ItemStack stack, ItemAbility itemAbility)
	{
		return ABILITIES.contains(itemAbility);
	}
}

package net.swedz.dreadful_abominations.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.swedz.dreadful_abominations.DAComponents;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.geas.vampirism.VampirismGeas;
import net.swedz.dreadful_abominations.text.DAStyles;
import team.lodestar.lodestone.handlers.screenparticle.ParticleEmitterHandler;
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

public final class BloodBottleItem extends Item implements ParticleEmitterHandler.ItemParticleSupplier
{
	private static final BloodTier.Food FALLBACK_FOOD_WHEN_VAMPIRE = new BloodTier.Food(0, 0, List.of());
	
	private static final BloodTier.Food FOOD_WHEN_NOT_VAMPIRE = new BloodTier.Food(
			0,
			0,
			List.of(
					new FoodProperties.PossibleEffect(
							() -> new MobEffectInstance(MobEffects.POISON, 5 * 20, 0),
							1
					),
					new FoodProperties.PossibleEffect(
							() -> new MobEffectInstance(MobEffects.HUNGER, 30 * 20, 0),
							1
					),
					new FoodProperties.PossibleEffect(
							() -> new MobEffectInstance(MobEffects.CONFUSION, 5 * 20, 0),
							1
					)
			)
	);
	
	private static FoodProperties withConvertsToBottle(BloodTier.Food food)
	{
		var properties = food.toProperties();
		return new FoodProperties(
				properties.nutrition(),
				properties.saturation(),
				properties.canAlwaysEat(),
				properties.eatSeconds(),
				Optional.of(new ItemStack(Items.GLASS_BOTTLE)),
				properties.effects()
		);
	}
	
	public BloodBottleItem(Properties properties)
	{
		super(properties
				.craftRemainder(Items.GLASS_BOTTLE));
	}
	
	@Override
	public void verifyComponentsAfterLoad(ItemStack stack)
	{
		var bloodTier = stack.get(DAComponents.BLOOD_TIER);
		if(bloodTier == null)
		{
			var server = ServerLifecycleHooks.getCurrentServer();
			if(server == null)
			{
				return;
			}
			bloodTier = BloodTier.getFallback(server.registryAccess());
			if(bloodTier != null)
			{
				stack.set(DAComponents.BLOOD_TIER, bloodTier);
			}
		}
		stack.set(DataComponents.RARITY, bloodTier.value().rarity());
	}
	
	@Override
	public String getDescriptionId(ItemStack stack)
	{
		var bloodTier = stack.get(DAComponents.BLOOD_TIER);
		if(bloodTier != null)
		{
			return bloodTier.getKey().location().toLanguageKey("item." + DreadfulAbominations.ID + ".blood_bottle");
		}
		return super.getDescriptionId(stack);
	}
	
	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag)
	{
		var bloodTier = stack.get(DAComponents.BLOOD_TIER);
		if(bloodTier != null)
		{
			lines.add(Component.translatable(bloodTier.getKey().location().toLanguageKey("item." + DreadfulAbominations.ID + ".blood_bottle", "description")).withStyle(DAStyles.SUBTEXT));
		}
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack)
	{
		return UseAnim.DRINK;
	}
	
	@Override
	public FoodProperties getFoodProperties(ItemStack stack, LivingEntity entity)
	{
		var food = FOOD_WHEN_NOT_VAMPIRE;
		if(VampirismGeas.isVampire(entity))
		{
			var bloodTier = stack.get(DAComponents.BLOOD_TIER);
			food = bloodTier != null ?
					bloodTier.value().food() :
					FALLBACK_FOOD_WHEN_VAMPIRE;
		}
		return withConvertsToBottle(food);
	}
	
	@Override
	public void spawnEarlyParticles(ScreenParticleHolder target, Level level, float partialTick, ItemStack stack, float x, float y)
	{
		var bloodTier = stack.get(DAComponents.BLOOD_TIER);
		if(bloodTier != null && bloodTier.value().particles().isPresent())
		{
			var particles = bloodTier.value().particles().get();
			
			var color = new Color(particles.color());
			float alphaMultiplier = particles.alpha();
			double yOffset = 2;
			double xOffset = 0;
			float scale = 1;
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
}

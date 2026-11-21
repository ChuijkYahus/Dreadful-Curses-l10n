package net.swedz.dreadful_abominations.item;

import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.swedz.dreadful_abominations.DADamageTypes;
import net.swedz.dreadful_abominations.DAItems;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.geas.vampirism.VampirismGeas;

@EventBusSubscriber(modid = DreadfulAbominations.ID)
public final class BloodBottleItem extends Item
{
	private static final FoodProperties FOOD_WHEN_VAMPIRE = new FoodProperties.Builder()
			.usingConvertsTo(Items.GLASS_BOTTLE)
			.alwaysEdible()
			.nutrition(5)
			.saturationModifier(6)
			.build();
	
	private static final FoodProperties FOOD_WHEN_NOT_VAMPIRE = new FoodProperties.Builder()
			.usingConvertsTo(Items.GLASS_BOTTLE)
			.alwaysEdible()
			.effect(() -> new MobEffectInstance(MobEffects.POISON, 5 * 20, 0), 1)
			.effect(() -> new MobEffectInstance(MobEffects.HUNGER, 30 * 20, 0), 1)
			.effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 5 * 20, 0), 1)
			.build();
	
	public BloodBottleItem(Properties properties)
	{
		super(properties
				.craftRemainder(Items.GLASS_BOTTLE));
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack)
	{
		return UseAnim.DRINK;
	}
	
	@Override
	public FoodProperties getFoodProperties(ItemStack stack, LivingEntity entity)
	{
		return VampirismGeas.isVampire(entity) ? FOOD_WHEN_VAMPIRE : FOOD_WHEN_NOT_VAMPIRE;
	}
	
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onBloodDrainEntity(PlayerInteractEvent.EntityInteract event)
	{
		var player = event.getEntity();
		var stack = event.getItemStack();
		
		if(!player.level().isClientSide() &&
		   stack.is(Items.GLASS_BOTTLE) &&
		   VampirismGeas.isVampire(player) &&
		   event.getTarget() instanceof LivingEntity target &&
		   target.isAttackable() &&
		   !target.skipAttackInteraction(player) &&
		   !target.getType().is(EntityTypeTags.UNDEAD))
		{
			var vampirism = VampirismGeas.getVampirismOf(player);
			var damageSource = DADamageTypes.vampiricBite(player);
			if(target.hurt(damageSource, vampirism.getBiteDamage()))
			{
				stack.consume(1, player);
				
				var resultStack = new ItemStack(DAItems.BLOOD_BOTTLE);
				if(!player.getInventory().add(resultStack))
				{
					player.drop(resultStack, false);
				}
			}
		}
	}
}

package net.swedz.dreadful_curses.geas.monsterhunter;

import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.swedz.dreadful_curses.DreadfulAttributes;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.effect.BolsteringMightMobEffect;
import net.swedz.dreadful_curses.effect.GuiltMobEffect;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.CustomColoredGeas;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;

import java.awt.Color;
import java.util.function.Consumer;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class MonsterHunterOathGeas extends ExtendedGeasEffect implements CustomColoredGeas
{
	public MonsterHunterOathGeas()
	{
		super(DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER.get());
	}
	
	@Override
	public void addTooltipComponents(
			LivingEntity entity,
			Consumer<Component> lines,
			TooltipFlag flag
	)
	{
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEUTRAL);
		
		lines.accept(DreadfulCurses.text().effect().positive().fightingMonstersGrantsBolsteringMight());
		lines.accept(DreadfulCurses.text().effect().positive().monstersStruggleToTrackYou());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.POSITIVE);
		
		lines.accept(DreadfulCurses.text().effect().negative().hurtingInnocentsBringsGuilt());
		lines.accept(DreadfulCurses.text().effect().negative().cursedItemsForbidden());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEGATIVE);
	}
	
	@Override
	public boolean isCompatibleWith(GeasEffectType other)
	{
		return !other.is(DreadfulTags.Geasa.INCOMPATIBLE_WITH_CURSES);
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(
			LivingEntity entity,
			Multimap<Holder<Attribute>, AttributeModifier> modifiers
	)
	{
		this.addAttributeModifier(modifiers, DreadfulAttributes.NEGATIVE_EFFECT_DURATION, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		return modifiers;
	}
	
	@SubscribeEvent
	private static void onEntityVisibility(LivingEvent.LivingVisibilityEvent event)
	{
		if(GeasEffectHandler.hasGeasEffect(event.getEntity(), DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER))
		{
			event.modifyVisibility(0.5);
		}
	}
	
	@SubscribeEvent
	private static void onFinishUsing(LivingEntityUseItemEvent.Finish event)
	{
		var entity = event.getEntity();
		var item = event.getItem();
		
		if(!entity.level().isClientSide() &&
		   item.is(DreadfulTags.Items.CURSED) &&
		   GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER))
		{
			GuiltMobEffect.bestow(entity, true);
		}
	}
	
	private static void handleAttackingWithCursedItems(
			LivingEntity attacker,
			DamageSource damageSource
	)
	{
		var weapon = damageSource.getWeaponItem();
		if(damageSource.getDirectEntity() instanceof ThrowableItemProjectile projectileItem)
		{
			weapon = projectileItem.getItem();
		}
		if(weapon != null &&
		   weapon.is(DreadfulTags.Items.CURSED))
		{
			GuiltMobEffect.bestow(attacker, true);
		}
	}
	
	private static boolean isInnocent(LivingEntity victim)
	{
		if(!(victim instanceof Player) &&
		   isReallyLiving(victim) &&
		   !CursedGeasHelper.isMonstrous(victim))
		{
			boolean isAggressive = victim instanceof Mob mob &&
								   mob.getTarget() != null;
			return !isAggressive;
		}
		return false;
	}
	
	private static void bestowGuiltIfInnocent(
			LivingEntity attacker,
			LivingEntity victim,
			boolean increment
	)
	{
		if(isInnocent(victim))
		{
			GuiltMobEffect.bestow(attacker, increment);
		}
	}
	
	private static void bestowBolsteringMightIfMonstrous(
			LivingEntity attacker,
			LivingEntity victim,
			boolean increment
	)
	{
		if(CursedGeasHelper.isMonstrous(victim))
		{
			BolsteringMightMobEffect.bestow(attacker, increment);
		}
	}
	
	/// Minecraft is a little confusing with how it uses {@link LivingEntity}. For example, Armor Stands are considered
	/// "living entities". So this method checks that the entity is *really* a living entity. Which is to say that it
	/// is an entity that one would consider to be a "creature". It's a bit arbitrary, but I decided to say that what
	/// constitutes a creature is:
	/// - A player
	/// - A mob that has pathfinding goals or memories in its brain
	///   - Originally only included pathfinding goals. But, I include memories because I noticed that Allays don't use
	///     pathfinding goals and work purely off memories. It's a bit strange, and I figure there probably are other
	///     exceptions to the rule, so I added it just to be safe. Surely nobody makes a {@link Mob} entity that is not
	///     a "creature" and has goals and/or memories... right?
	///   - One exception I noticed is the Ender Dragon, which does not have goals or a brain, apparently. Including
	///     entities that inherit the type {@link Enemy} seems to cover such edge cases.
	/// - For any extreme outliers, there's also the tags that can be used to explicitly add or remove entities from
	///   this criterion.
	@SuppressWarnings("deprecation")
	private static boolean isReallyLiving(LivingEntity entity)
	{
		var type = entity.getType();
		if(type.is(DreadfulTags.EntityTypes.NOT_LIVING))
		{
			return false;
		}
		if(type.is(DreadfulTags.EntityTypes.LIVING) ||
		   entity instanceof Player)
		{
			return true;
		}
		if(entity instanceof Mob mob)
		{
			return entity instanceof Enemy ||
				   !mob.goalSelector.getAvailableGoals().isEmpty() ||
				   !mob.getBrain().getMemories().isEmpty();
		}
		return false;
	}
	
	@Override
	public void finalizedOutgoingDamageEvent(
			LivingDamageEvent.Post event,
			LivingEntity __,
			LivingEntity victim,
			ItemStack stack
	)
	{
		if(victim.level().isClientSide() ||
		   !(event.getSource().getEntity() instanceof LivingEntity attacker))
		{
			return;
		}
		handleAttackingWithCursedItems(attacker, event.getSource());
		bestowBolsteringMightIfMonstrous(attacker, victim, false);
		bestowGuiltIfInnocent(attacker, victim, false);
	}
	
	@Override
	public void outgoingDeathEvent(
			LivingDeathEvent event,
			LivingEntity __,
			LivingEntity victim,
			ItemStack stack
	)
	{
		if(victim.level().isClientSide() ||
		   !(event.getSource().getEntity() instanceof LivingEntity attacker))
		{
			return;
		}
		bestowBolsteringMightIfMonstrous(attacker, victim, true);
		bestowGuiltIfInnocent(attacker, victim, true);
	}
	
	@Override
	public Color getPrimaryColor()
	{
		return new Color(75, 243, 218);
	}
	
	@Override
	public Color getSecondaryColor()
	{
		return new Color(100, 100, 100);
	}
	
	@Override
	public Color getParticlesPrimaryColor()
	{
		return new Color(255, 255, 0);
	}
	
	@Override
	public Color getParticlesSecondaryColor()
	{
		return new Color(255, 255, 0);
	}
}

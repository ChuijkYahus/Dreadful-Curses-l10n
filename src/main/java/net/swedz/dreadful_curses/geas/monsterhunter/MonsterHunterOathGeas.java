package net.swedz.dreadful_curses.geas.monsterhunter;

import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.MalumAttributes;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;

import java.util.function.Consumer;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class MonsterHunterOathGeas extends ExtendedGeasEffect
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
		
		lines.accept(DreadfulCurses.text().effect().positive().slayingMonstersBringsJoy());
		lines.accept(DreadfulCurses.text().effect().positive().monstersStruggleToTrackYou());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.POSITIVE);
		
		lines.accept(DreadfulCurses.text().effect().negative().hurtingInnocentsBringsYouGuilt());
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
		this.addAttributeModifier(modifiers, MalumAttributes.SCYTHE_PROFICIENCY, -0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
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
}

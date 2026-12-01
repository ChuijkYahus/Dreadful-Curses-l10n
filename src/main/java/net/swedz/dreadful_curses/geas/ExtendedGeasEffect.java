package net.swedz.dreadful_curses.geas;

import com.sammy.malum.core.systems.geas.GeasEffect;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.TooltipFlag;

import java.util.function.Consumer;

public abstract class ExtendedGeasEffect extends GeasEffect
{
	public ExtendedGeasEffect(GeasEffectType type)
	{
		super(type);
	}
	
	public boolean isCompatibleWith(GeasEffectType other)
	{
		return true;
	}
	
	public boolean canSwear(LivingEntity entity)
	{
		return true;
	}
	
	protected final void addAttributeTooltipComponents(
			Consumer<Component> lines,
			TooltipFlag flag,
			Attribute.Sentiment sentiment
	)
	{
		for(var entry : this.createAttributeModifiers(null).entries())
		{
			var attribute = entry.getKey().value();
			var trueSentiment = attribute.sentiment;
			boolean isPositive = entry.getValue().amount() > 0;
			if(!isPositive)
			{
				if(attribute.sentiment == Attribute.Sentiment.POSITIVE)
				{
					trueSentiment = Attribute.Sentiment.NEGATIVE;
				}
				else if(attribute.sentiment == Attribute.Sentiment.NEGATIVE)
				{
					trueSentiment = Attribute.Sentiment.POSITIVE;
				}
			}
			if(trueSentiment != sentiment)
			{
				continue;
			}
			this.addTooltipComponent(entry, lines, flag);
		}
	}
	
	public void addEarlyTooltipComponent(Consumer<Component> lines)
	{
	}
	
	public void addLateTooltipComponent(Consumer<Component> lines)
	{
	}
	
	public void beforeAdd(LivingEntity entity)
	{
	}
	
	public void afterRemove(LivingEntity entity)
	{
	}
	
	public void afterForswear(LivingEntity entity)
	{
	}
}

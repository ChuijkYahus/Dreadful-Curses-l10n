package net.swedz.dreadful_curses.geas;

import com.sammy.malum.core.systems.geas.GeasEffect;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulAttachments;

import javax.annotation.OverridingMethodsMustInvokeSuper;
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
	
	public void appendRequirementTooltip(Consumer<Component> lines)
	{
	}
	
	public void add(LivingEntity entity)
	{
	}
	
	@OverridingMethodsMustInvokeSuper
	public void remove(LivingEntity entity)
	{
		if(this instanceof TransformationGeas geas)
		{
			entity.removeData(DreadfulAttachments.TRANSFORMATION);
		}
	}
	
	public void afterForswear(LivingEntity entity)
	{
	}
}

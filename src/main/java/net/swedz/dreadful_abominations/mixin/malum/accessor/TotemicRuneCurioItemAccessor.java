package net.swedz.dreadful_abominations.mixin.malum.accessor;

import com.sammy.malum.common.item.curiosities.curios.runes.TotemicRuneCurioItem;
import com.sammy.malum.core.systems.registry.rite.RiteEffectHolder;
import com.sammy.malum.core.systems.rite.effect.SpiritRitePotionEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
		value = TotemicRuneCurioItem.class,
		remap = false
)
public interface TotemicRuneCurioItemAccessor
{
	@Accessor("effect")
	RiteEffectHolder<? extends SpiritRitePotionEffect<?>> getEffect();
}

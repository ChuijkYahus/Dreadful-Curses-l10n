package net.swedz.dreadful_abominations.geas;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public final class GeasTooltips
{
	private static String toEffectLanguageKey(ResourceLocation id)
	{
		return id.getNamespace() + ".effect.geas." + id.getPath();
	}
	
	public static Component positiveEffect(Component text)
	{
		return Component.translatable("malum.effect.positive", text).withStyle(ChatFormatting.BLUE);
	}
	
	public static Component negativeEffect(Component text)
	{
		return Component.translatable("malum.effect.negative", text).withStyle(ChatFormatting.RED);
	}
}

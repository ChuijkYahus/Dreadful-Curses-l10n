package net.swedz.dreadful_abominations.client.tooltip;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.swedz.dreadful_abominations.DAComponents;
import net.swedz.dreadful_abominations.DAItems;
import org.joml.Matrix4f;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public final class BloodContainerTooltipComponent implements ClientTooltipComponent
{
	/// This is a bit of a hack to cache the {@link ItemStack} so that Malum GUI particles don't reset every time the
	/// tooltip is re-created.
	private static final Cache<ResourceLocation, ItemStack> BOTTLE_STACK_CACHE = CacheBuilder.newBuilder()
			.expireAfterAccess(1, TimeUnit.MINUTES)
			.build();
	
	private final BloodContainerTooltipData data;
	
	private final ItemStack bottleStack;
	
	public BloodContainerTooltipComponent(BloodContainerTooltipData data)
	{
		this.data = data;
		
		try
		{
			var bloodTierHolder = data.container().tier();
			this.bottleStack = BOTTLE_STACK_CACHE.get(
					bloodTierHolder.getKey().location(),
					() ->
					{
						var bottleStack = new ItemStack(DAItems.BLOOD_BOTTLE);
						bottleStack.set(DAComponents.BLOOD_TIER, bloodTierHolder);
						return bottleStack;
					}
			);
		}
		catch(ExecutionException ex)
		{
			throw new RuntimeException(ex);
		}
	}
	
	private Component getTextLine()
	{
		var bloodTierHolder = data.container().tier();
		var bloodTier = bloodTierHolder.value();
		return Component
				.literal(data.container().amount() + " / " + data.container().max() + " : ")
				.append(Component.translatable(bloodTierHolder.getKey().location().toLanguageKey("blood_tier")))
				.withColor(bloodTier.color());
	}
	
	@Override
	public int getHeight()
	{
		return 18;
	}
	
	@Override
	public int getWidth(Font font)
	{
		var bloodTierHolder = data.container().tier();
		var bloodTier = bloodTierHolder.value();
		return font.width(this.getTextLine()) + 18;
	}
	
	@Override
	public void renderText(Font font, int x, int y, Matrix4f matrix, MultiBufferSource.BufferSource buffer)
	{
		var bloodTierHolder = data.container().tier();
		var bloodTier = bloodTierHolder.value();
		font.drawInBatch(this.getTextLine(), x + 18, y + 5, bloodTier.color(), true, matrix, buffer, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
	}
	
	@Override
	public void renderImage(Font font, int x, int y, GuiGraphics graphics)
	{
		graphics.renderItem(bottleStack, x, y);
	}
}

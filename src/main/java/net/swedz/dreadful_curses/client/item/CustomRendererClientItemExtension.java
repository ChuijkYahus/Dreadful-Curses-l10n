package net.swedz.dreadful_curses.client.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Supplier;

public final class CustomRendererClientItemExtension implements IClientItemExtensions
{
	private final Supplier<BlockEntityWithoutLevelRenderer> renderer;
	
	public CustomRendererClientItemExtension(Supplier<BlockEntityWithoutLevelRenderer> renderer)
	{
		this.renderer = renderer;
	}
	
	@Override
	public BlockEntityWithoutLevelRenderer getCustomRenderer()
	{
		return renderer.get();
	}
}

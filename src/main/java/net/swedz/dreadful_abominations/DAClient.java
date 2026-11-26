package net.swedz.dreadful_abominations;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.BatRenderer;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.swedz.dreadful_abominations.client.model.entity.BatItemInHandLayer;
import net.swedz.dreadful_abominations.client.model.item.BloodTieredItemUnbakedModel;
import net.swedz.dreadful_abominations.client.renderer.BloodTieredItemRenderer;
import net.swedz.dreadful_abominations.client.tooltip.BloodContainerTooltipComponent;
import net.swedz.dreadful_abominations.client.tooltip.BloodContainerTooltipData;

import java.util.function.Supplier;

@Mod(value = DreadfulAbominations.ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = DreadfulAbominations.ID, value = Dist.CLIENT)
public final class DAClient
{
	public DAClient(IEventBus bus, ModContainer container)
	{
		DAKeybinds.init(bus);
	}
	
	@SubscribeEvent
	private static void onTickPost(ClientTickEvent.Post event)
	{
		for(var keybind : DAKeybinds.Registry.getMappings())
		{
			while(keybind.holder().get().consumeClick())
			{
				keybind.action().run();
			}
		}
	}
	
	@SubscribeEvent
	private static void registerGeometryLoaders(ModelEvent.RegisterGeometryLoaders event)
	{
		event.register(BloodTieredItemUnbakedModel.ID, BloodTieredItemUnbakedModel.LOADER);
	}
	
	private static IClientItemExtensions customItemRendererExtension(Supplier<BlockEntityWithoutLevelRenderer> renderer)
	{
		return new IClientItemExtensions()
		{
			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer()
			{
				return renderer.get();
			}
		};
	}
	
	@SubscribeEvent
	private static void registerClientExtensions(RegisterClientExtensionsEvent event)
	{
		event.registerItem(
				customItemRendererExtension(BloodTieredItemRenderer::new),
				DAItems.BLOOD_BOTTLE.asItem(),
				DAItems.BLOODLUST.asItem()
		);
	}
	
	@SubscribeEvent
	private static void registerClientTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event)
	{
		event.register(BloodContainerTooltipData.class, BloodContainerTooltipComponent::new);
	}
	
	@SubscribeEvent
	private static void addEntityLayers(EntityRenderersEvent.AddLayers event)
	{
		if(event.getRenderer(EntityType.BAT) instanceof BatRenderer renderer)
		{
			renderer.addLayer(new BatItemInHandLayer<>(renderer, event.getContext().getItemInHandRenderer()));
		}
	}
}

package net.swedz.dreadful_curses.datagen.client.provider;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulItems;
import net.swedz.dreadful_curses.client.model.item.BloodTieredItemUnbakedModel;
import net.swedz.dreadful_curses.datagen.builtin.BuiltinBloodTiers;
import net.swedz.tesseract.neoforge.helper.model.BasicCustomLoaderBuilder;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;

import java.util.function.Consumer;

public final class ItemModelsDatagenProvider extends ItemModelProvider
{
	public ItemModelsDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), DreadfulCurses.ID, event.getExistingFileHelper());
	}
	
	@Override
	protected void registerModels()
	{
		for(ItemHolder item : DreadfulItems.values())
		{
			if(item.hasModelProvider())
			{
				item.modelProvider().accept(this);
			}
		}
	}
	
	private static Consumer<ItemModelProvider> bloodTiered(
			ItemHolder item,
			String parentModel
	)
	{
		return (provider) ->
		{
			var builder = provider
					.getBuilder(item.identifier().id())
					.parent(new ModelFile.UncheckedModelFile(parentModel))
					.customLoader((parent, efh) -> new BasicCustomLoaderBuilder<>(BloodTieredItemUnbakedModel.ID, parent, efh)).end();
			
			var fallbackTexture = item.identifier().location().withPrefix("item/");
			if(provider.existingFileHelper.exists(fallbackTexture, ModelProvider.TEXTURE))
			{
				builder.texture("fallback", item.identifier().location().withPrefix("item/"));
			}
			
			for(var tierId : BuiltinBloodTiers.values().keySet())
			{
				builder.texture(
						DreadfulCurses.id(tierId).toString(),
						item.identifier().location().withPrefix("item/").withSuffix("/" + tierId)
				);
			}
		};
	}
	
	public static Consumer<ItemModelProvider> bloodTieredGenerated(ItemHolder item)
	{
		return bloodTiered(item, "item/generated");
	}
	
	public static Consumer<ItemModelProvider> bloodTieredHandheld(ItemHolder item)
	{
		return bloodTiered(item, "item/handheld");
	}
	
	public static Consumer<ItemModelBuilder> lanternGenerated(ItemHolder item)
	{
		return (builder) -> builder
				.parent(new ModelFile.UncheckedModelFile(DreadfulCurses.ID + ":item/generated_lantern"))
				.texture("layer0", ResourceLocation.fromNamespaceAndPath(item.identifier().modId(), "item/" + item.identifier().id()));
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}

package net.swedz.dreadful_abominations.client.model.item;

import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.geometry.IGeometryBakingContext;
import net.neoforged.neoforge.client.model.geometry.IGeometryLoader;
import net.neoforged.neoforge.client.model.geometry.IUnbakedGeometry;
import net.neoforged.neoforge.client.model.geometry.UnbakedGeometryHelper;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.tesseract.neoforge.helper.model.ModelHelper;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public final class BloodTieredItemUnbakedModel implements IUnbakedGeometry<BloodTieredItemUnbakedModel>
{
	public static final ResourceLocation ID = DreadfulAbominations.id("blood_tiered");
	
	public static final IGeometryLoader<BloodTieredItemUnbakedModel> LOADER = (json, context) ->
			new BloodTieredItemUnbakedModel(ModelHelper.gatherTextures(json, "textures"));
	
	private final LinkedHashMap<String, Material> textures;
	
	private BloodTieredItemUnbakedModel(LinkedHashMap<String, Material> textures)
	{
		this.textures = textures;
	}
	
	@Override
	public BakedModel bake(
			IGeometryBakingContext context,
			ModelBaker baker,
			Function<Material, TextureAtlasSprite> spriteGetter,
			ModelState modelState,
			ItemOverrides overrides
	)
	{
		var rootTransform = context.getRootTransform();
		if(!rootTransform.isIdentity())
		{
			modelState = UnbakedGeometryHelper.composeRootTransformIntoModelState(modelState, rootTransform);
		}
		
		var particle = spriteGetter.apply(context.getMaterial("particle"));
		
		Map<String, TextureAtlasSprite> sprites = Maps.newHashMap();
		for(var entry : textures.entrySet())
		{
			sprites.put(entry.getKey(), spriteGetter.apply(entry.getValue()));
		}
		
		return new BloodTieredItemBakedModel(
				context.getTransforms(),
				context.useAmbientOcclusion(),
				context.isGui3d(),
				context.useBlockLight(),
				modelState,
				particle,
				sprites
		);
	}
}

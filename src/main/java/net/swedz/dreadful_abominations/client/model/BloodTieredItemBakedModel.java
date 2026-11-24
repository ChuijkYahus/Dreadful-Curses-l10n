package net.swedz.dreadful_abominations.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.model.CompositeModel;
import net.neoforged.neoforge.client.model.IDynamicBakedModel;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.geometry.UnbakedGeometryHelper;
import net.swedz.dreadful_abominations.component.blood.BloodTierModelData;

import java.util.List;
import java.util.Map;

public final class BloodTieredItemBakedModel implements IDynamicBakedModel
{
	private final ItemTransforms     transforms;
	private final boolean            useAmbientOcclusion;
	private final boolean            isGui3d;
	private final boolean            usesBlockLight;
	private final ModelState         modelState;
	private final TextureAtlasSprite particle;
	
	private final Map<String, TextureAtlasSprite> sprites;
	
	BloodTieredItemBakedModel(
			ItemTransforms transforms,
			boolean useAmbientOcclusion,
			boolean isGui3d,
			boolean usesBlockLight,
			ModelState modelState,
			TextureAtlasSprite particle,
			Map<String, TextureAtlasSprite> sprites
	)
	{
		this.transforms = transforms;
		this.useAmbientOcclusion = useAmbientOcclusion;
		this.isGui3d = isGui3d;
		this.usesBlockLight = usesBlockLight;
		this.modelState = modelState;
		this.particle = particle;
		
		this.sprites = sprites;
	}
	
	private static String textureKeyFor(BloodTierModelData data)
	{
		return data.tier()
				.map((tier) -> tier.getKey().location().toString())
				.orElse("fallback");
	}
	
	@Override
	public List<BakedQuad> getQuads(
			BlockState state,
			Direction direction,
			RandomSource random,
			ModelData modelData,
			RenderType renderType
	)
	{
		var data = modelData.get(BloodTierModelData.KEY);
		if(data == null)
		{
			return List.of();
		}
		var textureKey = textureKeyFor(data);
		var sprite = sprites.get(textureKey);
		
		if(sprite != null)
		{
			var builder = CompositeModel.Baked.builder(useAmbientOcclusion, isGui3d, usesBlockLight, particle, this.getOverrides(), transforms);
			var unbaked = UnbakedGeometryHelper.createUnbakedItemElements(0, sprite, null);
			return UnbakedGeometryHelper.bakeElements(unbaked, (__) -> sprite, modelState);
		}
		
		// TODO missing model
		return List.of();
	}
	
	@Override
	public boolean useAmbientOcclusion()
	{
		return useAmbientOcclusion;
	}
	
	@Override
	public boolean isGui3d()
	{
		return isGui3d;
	}
	
	@Override
	public boolean usesBlockLight()
	{
		return usesBlockLight;
	}
	
	@Override
	public boolean isCustomRenderer()
	{
		return true;
	}
	
	@Override
	public TextureAtlasSprite getParticleIcon()
	{
		return particle;
	}
	
	@Override
	public ItemOverrides getOverrides()
	{
		return ItemOverrides.EMPTY;
	}
	
	@Override
	public ChunkRenderTypeSet getRenderTypes(BlockState state, RandomSource rand, ModelData data)
	{
		return ChunkRenderTypeSet.of(RenderType.CUTOUT);
	}
	
	@Override
	public BakedModel applyTransform(ItemDisplayContext transformType, PoseStack poseStack, boolean applyLeftHandTransform)
	{
		IDynamicBakedModel.super.applyTransform(transformType, poseStack, applyLeftHandTransform);
		transforms.getTransform(transformType).apply(applyLeftHandTransform, poseStack);
		return this;
	}
}

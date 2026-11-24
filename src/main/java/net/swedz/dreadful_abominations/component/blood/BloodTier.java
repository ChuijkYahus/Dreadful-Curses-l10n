package net.swedz.dreadful_abominations.component.blood;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Rarity;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;

import java.util.List;
import java.util.Optional;

public record BloodTier(
		Rarity rarity,
		int color,
		Optional<TagKey<EntityType<?>>> includesTag,
		float damageAdditional,
		Food food,
		Optional<Particles> particles
)
{
	public static Holder<BloodTier> getFallback(RegistryAccess registryAccess)
	{
		return registryAccess
				.lookupOrThrow(BloodTier.KEY)
				.get(DATags.BloodTiers.FALLBACK)
				.flatMap((result) -> result.stream().findFirst())
				.orElse(null);
	}
	
	public static final ResourceKey<Registry<BloodTier>> KEY = ResourceKey.createRegistryKey(DreadfulAbominations.id("blood_tier"));
	
	public static final Codec<BloodTier> DIRECT_CODEC = RecordCodecBuilder.create((instance) -> instance
			.group(
					Rarity.CODEC.fieldOf("rarity").forGetter(BloodTier::rarity),
					Codec.INT.fieldOf("color").forGetter(BloodTier::color),
					TagKey.codec(Registries.ENTITY_TYPE).optionalFieldOf("includes_tag").forGetter(BloodTier::includesTag),
					Codec.FLOAT.fieldOf("damage_additional").forGetter(BloodTier::damageAdditional),
					Food.DIRECT_CODEC.fieldOf("food").forGetter(BloodTier::food),
					Particles.DIRECT_CODEC.optionalFieldOf("particles").forGetter(BloodTier::particles)
			)
			.apply(instance, BloodTier::new));
	
	public static final Codec<Holder<BloodTier>> CODEC = RegistryFixedCodec.create(KEY);
	
	public static final StreamCodec<RegistryFriendlyByteBuf, Holder<BloodTier>> STREAM_CODEC = ByteBufCodecs.holderRegistry(KEY);
	
	public record Food(
			int nutrition,
			float saturation,
			List<FoodProperties.PossibleEffect> effects
	)
	{
		public static final Codec<Food> DIRECT_CODEC = RecordCodecBuilder.create((instance) -> instance
				.group(
						ExtraCodecs.NON_NEGATIVE_INT.fieldOf("nutrition").forGetter(Food::nutrition),
						Codec.FLOAT.fieldOf("saturation").forGetter(Food::saturation),
						FoodProperties.PossibleEffect.CODEC.listOf().optionalFieldOf("effects", List.of()).forGetter(Food::effects)
				)
				.apply(instance, Food::new));
		
		public static final StreamCodec<RegistryFriendlyByteBuf, Food> DIRECT_STREAM_CODEC = StreamCodec.composite(
				ByteBufCodecs.VAR_INT,
				Food::nutrition,
				ByteBufCodecs.FLOAT,
				Food::saturation,
				FoodProperties.PossibleEffect.STREAM_CODEC.apply(ByteBufCodecs.list()),
				Food::effects,
				Food::new
		);
		
		public FoodProperties toProperties()
		{
			return new FoodProperties(
					nutrition,
					saturation,
					true,
					1.6f,
					Optional.empty(),
					effects
			);
		}
	}
	
	public record Particles(
			int color,
			float alpha
	)
	{
		public static final Codec<Particles> DIRECT_CODEC = RecordCodecBuilder.create((instance) -> instance
				.group(
						Codec.INT.fieldOf("color").forGetter(Particles::color),
						Codec.FLOAT.fieldOf("alpha").forGetter(Particles::alpha)
				)
				.apply(instance, Particles::new));
		
		public static final StreamCodec<RegistryFriendlyByteBuf, Particles> DIRECT_STREAM_CODEC = StreamCodec.composite(
				ByteBufCodecs.VAR_INT,
				Particles::color,
				ByteBufCodecs.FLOAT,
				Particles::alpha,
				Particles::new
		);
	}
}

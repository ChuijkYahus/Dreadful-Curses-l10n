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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Rarity;
import net.swedz.dreadful_abominations.DATags;
import net.swedz.dreadful_abominations.DreadfulAbominations;

import java.util.List;
import java.util.Optional;

public record BloodTier(
		Rarity rarity,
		int color,
		EntityPredicate predicate,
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
					EntityPredicate.CODEC.fieldOf("predicate").forGetter(BloodTier::predicate),
					Codec.FLOAT.fieldOf("damage_additional").forGetter(BloodTier::damageAdditional),
					Food.CODEC.fieldOf("food").forGetter(BloodTier::food),
					Particles.CODEC.optionalFieldOf("particles").forGetter(BloodTier::particles)
			)
			.apply(instance, BloodTier::new));
	
	public static final Codec<Holder<BloodTier>> CODEC = RegistryFixedCodec.create(KEY);
	
	public static final StreamCodec<RegistryFriendlyByteBuf, Holder<BloodTier>> STREAM_CODEC = ByteBufCodecs.holderRegistry(KEY);
	
	public record EntityPredicate(
			Optional<TagKey<EntityType<?>>> tag,
			Optional<Boolean> friendly
	)
	{
		public static final Codec<EntityPredicate> CODEC = RecordCodecBuilder.create((instance) -> instance
				.group(
						TagKey.codec(Registries.ENTITY_TYPE).optionalFieldOf("tag").forGetter(EntityPredicate::tag),
						Codec.BOOL.optionalFieldOf("friendly").forGetter(EntityPredicate::friendly)
				)
				.apply(instance, EntityPredicate::new));
		
		private boolean matchesTag(Entity entity)
		{
			return entity.getType().is(tag.orElseThrow());
		}
		
		private boolean matchesFriendly(LivingEntity attacker, Entity target)
		{
			return target instanceof TamableAnimal tamable &&
				   tamable.isOwnedBy(attacker);
		}
		
		public boolean matches(LivingEntity attacker, Entity target)
		{
			if(tag.isPresent() && !this.matchesTag(target))
			{
				return false;
			}
			if(friendly.isPresent() && !this.matchesFriendly(attacker, target))
			{
				return false;
			}
			return true;
		}
	}
	
	public record Food(
			int nutrition,
			float saturation,
			List<FoodProperties.PossibleEffect> effects
	)
	{
		public static final Codec<Food> CODEC = RecordCodecBuilder.create((instance) -> instance
				.group(
						ExtraCodecs.NON_NEGATIVE_INT.fieldOf("nutrition").forGetter(Food::nutrition),
						Codec.FLOAT.fieldOf("saturation").forGetter(Food::saturation),
						FoodProperties.PossibleEffect.CODEC.listOf().optionalFieldOf("effects", List.of()).forGetter(Food::effects)
				)
				.apply(instance, Food::new));
		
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
		public static final Codec<Particles> CODEC = RecordCodecBuilder.create((instance) -> instance
				.group(
						Codec.INT.fieldOf("color").forGetter(Particles::color),
						Codec.FLOAT.fieldOf("alpha").forGetter(Particles::alpha)
				)
				.apply(instance, Particles::new));
	}
}

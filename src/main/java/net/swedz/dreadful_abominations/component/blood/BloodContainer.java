package net.swedz.dreadful_abominations.component.blood;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record BloodContainer(
		Holder<BloodTier> tier,
		int max,
		int amount
)
{
	public static final Codec<BloodContainer> CODEC = RecordCodecBuilder.create((instance) -> instance
			.group(
					BloodTier.CODEC.fieldOf("tier").forGetter(BloodContainer::tier),
					Codec.INT.fieldOf("max").forGetter(BloodContainer::max),
					Codec.INT.fieldOf("amount").forGetter(BloodContainer::amount)
			)
			.apply(instance, BloodContainer::new));
	
	public static final StreamCodec<RegistryFriendlyByteBuf, BloodContainer> STREAM_CODEC = StreamCodec.composite(
			BloodTier.STREAM_CODEC,
			BloodContainer::tier,
			ByteBufCodecs.INT,
			BloodContainer::max,
			ByteBufCodecs.INT,
			BloodContainer::amount,
			BloodContainer::new
	);
	
	public BloodContainer insert(int amount)
	{
		int newAmount = Math.min(this.amount + amount, max);
		if(newAmount == this.amount)
		{
			return this;
		}
		return new BloodContainer(tier, max, newAmount);
	}
}

package net.swedz.dreadful_curses.component.blood;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.swedz.dreadful_curses.DreadfulComponents;

public record BloodContainer(
		Holder<BloodTier> tier,
		int amount
)
{
	public static final Codec<BloodContainer> CODEC = RecordCodecBuilder.create((instance) -> instance
			.group(
					BloodTier.CODEC.fieldOf("tier").forGetter(BloodContainer::tier),
					Codec.INT.fieldOf("amount").forGetter(BloodContainer::amount)
			)
			.apply(instance, BloodContainer::new));
	
	public static final StreamCodec<RegistryFriendlyByteBuf, BloodContainer> STREAM_CODEC = StreamCodec.composite(
			BloodTier.STREAM_CODEC,
			BloodContainer::tier,
			ByteBufCodecs.INT,
			BloodContainer::amount,
			BloodContainer::new
	);
	
	public BloodContainer insert(int amount)
	{
		int newAmount = this.amount + amount;
		if(newAmount == this.amount)
		{
			return this;
		}
		return new BloodContainer(tier, newAmount);
	}
	
	public BloodContainer extract(int amount)
	{
		int newAmount = Math.max(this.amount - amount, 0);
		if(newAmount == this.amount)
		{
			return this;
		}
		if(newAmount == 0)
		{
			return null;
		}
		return new BloodContainer(tier, newAmount);
	}
	
	public static Holder<BloodTier> getTierOf(ItemStack stack)
	{
		var tier = stack.get(DreadfulComponents.BLOOD_TIER);
		if(tier != null)
		{
			return tier;
		}
		var container = stack.get(DreadfulComponents.BLOOD_CONTAINER);
		if(container == null)
		{
			return null;
		}
		return container.tier();
	}
	
	public static int tryInsert(ItemStack stack, Holder<BloodTier> tier, int amount)
	{
		if(!stack.has(DreadfulComponents.BLOOD_CONTAINER_CAPACITY))
		{
			return 0;
		}
		int capacity = stack.get(DreadfulComponents.BLOOD_CONTAINER_CAPACITY);
		int maxInsert = Math.min(amount, capacity);
		var container = stack.get(DreadfulComponents.BLOOD_CONTAINER);
		if(container == null)
		{
			stack.set(DreadfulComponents.BLOOD_CONTAINER, new BloodContainer(tier, maxInsert));
			return maxInsert;
		}
		else if(!container.tier().is(tier.getKey()))
		{
			return 0;
		}
		int insert = Math.min(maxInsert, capacity - container.amount());
		var newContainer = container.insert(insert);
		if(newContainer == container)
		{
			return 0;
		}
		stack.set(DreadfulComponents.BLOOD_CONTAINER, newContainer);
		return insert;
	}
	
	public static int tryExtract(ItemStack stack, int amount)
	{
		if(!stack.has(DreadfulComponents.BLOOD_CONTAINER_CAPACITY))
		{
			return 0;
		}
		var container = stack.get(DreadfulComponents.BLOOD_CONTAINER);
		if(container == null)
		{
			return 0;
		}
		int extract = Math.min(amount, container.amount());
		var newContainer = container.extract(extract);
		if(newContainer == container)
		{
			return 0;
		}
		if(newContainer == null || newContainer.amount() == 0)
		{
			stack.remove(DreadfulComponents.BLOOD_CONTAINER);
			return extract;
		}
		stack.set(DreadfulComponents.BLOOD_CONTAINER, newContainer);
		return extract;
	}
}

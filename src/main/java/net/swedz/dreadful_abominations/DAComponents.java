package net.swedz.dreadful_abominations;

import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_abominations.component.blood.BloodContainer;
import net.swedz.dreadful_abominations.component.blood.BloodTier;

import java.util.function.Supplier;

public final class DAComponents
{
	private static final DeferredRegister.DataComponents REGISTRY = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, DreadfulAbominations.ID);
	
	public static final Supplier<DataComponentType<Holder<BloodTier>>> BLOOD_TIER               = register("blood_tier", BloodTier.CODEC, BloodTier.STREAM_CODEC);
	public static final Supplier<DataComponentType<Integer>>           BLOOD_CONTAINER_CAPACITY = register("blood_container_capacity", Codec.INT, ByteBufCodecs.INT);
	public static final Supplier<DataComponentType<BloodContainer>>    BLOOD_CONTAINER          = register("blood_container", BloodContainer.CODEC, BloodContainer.STREAM_CODEC);
	
	private static <D> DeferredHolder<DataComponentType<?>, DataComponentType<D>> register(String name, Codec<D> codec, StreamCodec<? super RegistryFriendlyByteBuf, D> streamCodec)
	{
		return REGISTRY.registerComponentType(
				name,
				(builder) -> builder
						.persistent(codec)
						.networkSynchronized(streamCodec)
		);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

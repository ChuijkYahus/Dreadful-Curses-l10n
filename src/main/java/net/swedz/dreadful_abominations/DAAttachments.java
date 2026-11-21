package net.swedz.dreadful_abominations;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class DAAttachments
{
	private static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, DreadfulAbominations.ID);
	
	public static final Supplier<AttachmentType<Boolean>> EYES_OF_THE_NIGHT = create(
			"eyes_of_the_night",
			() -> AttachmentType.builder(() -> true)
					.serialize(Codec.BOOL)
					.sync(ByteBufCodecs.BOOL)
					.copyOnDeath()
					.build()
	);
	
	private static <T> Supplier<AttachmentType<T>> create(String name, Supplier<AttachmentType<T>> supplier)
	{
		return REGISTRY.register(name, supplier);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

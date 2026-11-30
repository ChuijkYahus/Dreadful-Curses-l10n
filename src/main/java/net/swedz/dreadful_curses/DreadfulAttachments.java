package net.swedz.dreadful_curses;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.Unit;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public final class DreadfulAttachments
{
	private static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, DreadfulCurses.ID);
	
	public static final Supplier<AttachmentType<Boolean>> EYES_OF_THE_NIGHT = create(
			"eyes_of_the_night",
			() -> AttachmentType.builder(() -> true)
					.serialize(Codec.BOOL)
					.sync(ByteBufCodecs.BOOL)
					.copyOnDeath()
					.build()
	);
	
	public static final Supplier<AttachmentType<Unit>> TRANSFORMATION = create(
			"transformation",
			() -> AttachmentType.<Unit>builder(() -> null)
					.serialize(Unit.CODEC)
					.sync(ByteBufCodecs.BOOL.map((value) -> value ? Unit.INSTANCE : null, Objects::nonNull))
					.copyOnDeath()
					.build()
	);
	
	public static final Supplier<AttachmentType<List<MobEffectInstance>>> PERSISTED_MOB_EFFECTS = create(
			"persisted_mob_effects",
			() -> AttachmentType.<List<MobEffectInstance>>builder(() -> null)
					.build()
	);
	
	private static <T> Supplier<AttachmentType<T>> create(
			String name,
			Supplier<AttachmentType<T>> supplier
	)
	{
		return REGISTRY.register(name, supplier);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}

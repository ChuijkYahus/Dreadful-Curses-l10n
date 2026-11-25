package net.swedz.dreadful_abominations;

import com.google.common.collect.Sets;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.Util;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.util.Lazy;
import net.swedz.dreadful_abominations.client.EyesOfTheNightHandler;
import net.swedz.dreadful_abominations.geas.TransformationGeas;
import net.swedz.dreadful_abominations.geas.vampirism.VampirismGeas;
import net.swedz.dreadful_abominations.network.packet.SetTransformationStatePacket;
import org.lwjgl.glfw.GLFW;

import java.util.Collections;
import java.util.Set;
import java.util.function.Function;

public final class DAKeybinds
{
	public static final class Registry
	{
		private static final Set<Keybind> MAPPINGS = Sets.newHashSet();
		
		private static void init(RegisterKeyMappingsEvent event)
		{
			MAPPINGS.forEach((m) -> event.register(m.holder().get()));
		}
		
		private static void include(Keybind mapping)
		{
			MAPPINGS.add(mapping);
		}
		
		public static Set<Keybind> getMappings()
		{
			return Collections.unmodifiableSet(MAPPINGS);
		}
	}
	
	public static void init(IEventBus bus)
	{
		bus.addListener(RegisterKeyMappingsEvent.class, Registry::init);
	}
	
	public static final String CATEGORY = Util.makeDescriptionId("key.categories", DreadfulAbominations.id(DreadfulAbominations.ID));
	
	public static final Keybind TOGGLE_EYES_OF_THE_NIGHT = create(
			"toggle_eyes_of_the_night",
			"Toggle Eyes of the Night",
			(id) -> new KeyMapping(
					id,
					KeyConflictContext.IN_GAME,
					InputConstants.Type.KEYSYM,
					GLFW.GLFW_KEY_UNKNOWN,
					CATEGORY
			),
			DAKeybinds::toggleEyesOfTheNight
	);
	
	private static void toggleEyesOfTheNight()
	{
		var player = Minecraft.getInstance().player;
		if(VampirismGeas.isVampire(player))
		{
			EyesOfTheNightHandler.toggle();
		}
	}
	
	public static final Keybind TOGGLE_TRANSFORMATION = create(
			"toggle_transformation",
			"Toggle Transformation",
			(id) -> new KeyMapping(
					id,
					KeyConflictContext.IN_GAME,
					InputConstants.Type.KEYSYM,
					GLFW.GLFW_KEY_UNKNOWN,
					CATEGORY
			),
			DAKeybinds::toggleTransformation
	);
	
	private static void toggleTransformation()
	{
		var player = Minecraft.getInstance().player;
		var geas = TransformationGeas.getTransformationOf(player);
		if(geas != null)
		{
			var state = !player.hasData(DAAttachments.TRANSFORMATION);
			if(state)
			{
				var entityType = geas.getTransformationEntityType();
				var entityTypeId = BuiltInRegistries.ENTITY_TYPE.getResourceKey(entityType).orElseThrow();
				player.setData(DAAttachments.TRANSFORMATION, entityTypeId);
			}
			else
			{
				player.removeData(DAAttachments.TRANSFORMATION);
			}
			geas.onTransform(player, state);
			new SetTransformationStatePacket(state).sendToServer();
		}
	}
	
	private static Keybind create(String name, String englishName, Function<String, KeyMapping> creator, Runnable action)
	{
		var id = DreadfulAbominations.id(name);
		var descriptionId = Util.makeDescriptionId("key", id);
		var keybind = new Keybind(id, descriptionId, englishName, Lazy.of(() -> creator.apply(descriptionId)), action);
		Registry.include(keybind);
		return keybind;
	}
	
	public record Keybind(
			ResourceLocation id,
			String descriptionId,
			String englishName,
			Lazy<KeyMapping> holder,
			Runnable action
	)
	{
	}
}

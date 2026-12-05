package net.swedz.dreadful_curses;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.dreadful_curses.network.DreadfulPackets;
import net.swedz.dreadful_curses.text.DreadfulStyles;
import net.swedz.dreadful_curses.text.DreadfulText;
import net.swedz.tesseract.api.Assert;
import net.swedz.tesseract.neoforge.lang.LangManager;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;
import net.swedz.tesseract.neoforge.tooltip.Parser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(DreadfulCurses.ID)
public final class DreadfulCurses
{
	public static final String ID = "dreadful_curses";
	public static final String NAME = "Malum: Dreadful Curses";
	
	public static ResourceLocation id(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(ID, path);
	}
	
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	
	public DreadfulCurses(
			IEventBus bus,
			ModContainer container
	)
	{
		setupText();
		
		DreadfulAttachments.init(bus);
		DreadfulAttributes.init(bus);
		DreadfulComponents.init(bus);
		DreadfulCreativeTabs.init(bus);
		DreadfulGeasa.init(bus);
		DreadfulItems.init(bus);
		DreadfulMobEffects.init(bus);
		DreadfulParticles.init(bus);
		DreadfulSounds.init(bus);
		DreadfulPackets.init(bus);
		
		bus.addListener((DataPackRegistryEvent.NewRegistry event) ->
				event.dataPackRegistry(BloodTier.KEY, BloodTier.DIRECT_CODEC, BloodTier.DIRECT_CODEC));
		
		bus.addListener(
				FMLCommonSetupEvent.class,
				(event) -> event.enqueueWork(DreadfulCurses::triggerRegistrationListeners)
		);
	}
	
	private static void triggerRegistrationListeners()
	{
		DreadfulItems.values().forEach(ItemHolder::triggerRegistrationListener);
	}
	
	private static DreadfulText TEXT;
	
	public static DreadfulText text()
	{
		Assert.notNull(TEXT, "Text not yet loaded");
		return TEXT;
	}
	
	private static void setupText()
	{
		var instance = new LangManager(ID)
				.builtinColorStyles()
				.style("subtext", DreadfulStyles.SUBTEXT)
				.style("geas_header", DreadfulStyles.GEAS_HEADER)
				.style("geas_supersedes", DreadfulStyles.GEAS_SUPERSEDES)
				.style("geas_effect.base", Style.EMPTY.applyFormat(ChatFormatting.DARK_GREEN))
				.style("geas_effect.positive", Style.EMPTY.applyFormat(ChatFormatting.BLUE))
				.style("geas_effect.negative", Style.EMPTY.applyFormat(ChatFormatting.RED))
				.style("keyword", DreadfulStyles.KEYWORD)
				.style("debug_info", DreadfulStyles.DEBUG_INFO)
				
				.builtinParsers()
				.parser(GeasEffectType.class, () -> (value) -> Component.translatable(value.getLangKey()))
				.parser("percentage", float.class, () -> (value) -> Parser.FLOAT_PERCENTAGE.parse(value, 0))
				.parser("boxed.keybind", String.class, () -> (key) -> text().boxedKeybind(key))
				.parser("boxed.debug_info", float.class, () -> (value) -> text().boxedDebugInfo(value))
				
				.build(DreadfulText.class)
				.load();
		LanguageDatagenProvider.include(instance);
		TEXT = instance.lang();
	}
}

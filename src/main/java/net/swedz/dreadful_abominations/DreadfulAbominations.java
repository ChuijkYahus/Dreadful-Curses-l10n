package net.swedz.dreadful_abominations;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.dreadful_abominations.network.DAPackets;
import net.swedz.dreadful_abominations.text.DAText;
import net.swedz.tesseract.api.Assert;
import net.swedz.tesseract.neoforge.lang.LangManager;
import net.swedz.tesseract.neoforge.tooltip.Parser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(DreadfulAbominations.ID)
public final class DreadfulAbominations
{
	public static final String ID   = "dreadful_abominations";
	public static final String NAME = "Malum: Dreadful Abominations";
	
	public static ResourceLocation id(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(ID, path);
	}
	
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	
	public DreadfulAbominations(IEventBus bus, ModContainer container)
	{
		setupText();
		
		DAAttachments.init(bus);
		DAAttributes.init(bus);
		DAComponents.init(bus);
		DACreativeTabs.init(bus);
		DAGeasa.init(bus);
		DAItems.init(bus);
		DAPackets.init(bus);
		
		bus.addListener((DataPackRegistryEvent.NewRegistry event) ->
		{
			event.dataPackRegistry(BloodTier.KEY, BloodTier.DIRECT_CODEC, BloodTier.DIRECT_CODEC);
		});
	}
	
	private static DAText TEXT;
	
	public static DAText text()
	{
		Assert.notNull(TEXT, "Text not yet loaded");
		return TEXT;
	}
	
	private static void setupText()
	{
		var instance = new LangManager(ID)
				.builtinColorStyles()
				.style("keyword", Style.EMPTY.applyFormats(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC))
				.style("debug_info", Style.EMPTY.applyFormats(ChatFormatting.GRAY))
				
				.builtinParsers()
				.parser("percentage", float.class, () -> (value) -> Parser.FLOAT_PERCENTAGE.parse(value, 0))
				.parser("boxed.keybind", String.class, () -> (key) -> text().boxedKeybind(key))
				.parser("boxed.debug_info", float.class, () -> (value) -> text().boxedDebugInfo(value))
				
				.build(DAText.class)
				.load();
		LanguageDatagenProvider.include(instance);
		TEXT = instance.lang();
	}
}

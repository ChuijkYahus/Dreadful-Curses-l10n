package net.swedz.dreadful_abominations.text;

import net.minecraft.network.chat.MutableComponent;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.Parsed;
import net.swedz.tesseract.neoforge.lang.annotation.ParsedDecimal;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DAText
{
	@LangKey(
			text = "[%s]",
			includeFallback = true,
			datagen = false
	)
	@WithStyle("keyword")
	MutableComponent boxedKeybind(
			@Parsed("keybind") String key
	);
	
	@LangKey(
			text = "[%s]",
			includeFallback = true,
			datagen = false
	)
	@WithStyle("debug_info")
	MutableComponent boxedDebugInfo(
			@ParsedDecimal(1) float value
	);
	
	@TextSubSection(skipPath = true)
	DAGeasEffectText geasEffect();
}

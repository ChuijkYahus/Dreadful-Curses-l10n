package net.swedz.dreadful_curses.text;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.network.chat.MutableComponent;
import net.swedz.dreadful_curses.text.effect.DreadfulEffectText;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.Parsed;
import net.swedz.tesseract.neoforge.lang.annotation.ParsedDecimal;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DreadfulText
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
	
	@LangKey(text = "Supersedes %s")
	@WithStyle("geas_supersedes")
	MutableComponent supersedesGeas(
			GeasEffectType geasType
	);
	
	@TextSubSection
	DreadfulEffectText effect();
}

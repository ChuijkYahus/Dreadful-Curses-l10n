package net.swedz.dreadful_curses.text.effect;

import net.minecraft.network.chat.MutableComponent;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DreadfulEffectText
{
	@TextSubSection
	WhenHeader when();
	
	interface WhenHeader
	{
		@LangKey(
				value = "item.modifiers.hand",
				datagen = false
		)
		@WithStyle("gray")
		MutableComponent held();
		
		@LangKey(
				value = "malum.gui.geas.sworn",
				datagen = false
		)
		@WithStyle("geas_header")
		MutableComponent sworn();
		
		@LangKey(text = "When Transformed:")
		@WithStyle("geas_header")
		MutableComponent transformed();
		
		@LangKey(text = "When Forsworn:")
		@WithStyle("geas_header")
		MutableComponent forsworn();
	}
	
	@TextSubSection
	DreadfulBaseEffectText base();
	
	@TextSubSection
	DreadfulPositiveEffectText positive();
	
	@TextSubSection
	DreadfulNegativeEffectText negative();
}

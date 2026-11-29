package net.swedz.dreadful_curses.text.effect;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DreadfulBaseEffectText
{
	@LangKey(
			text = " %s",
			includeFallback = true,
			datagen = false
	)
	@WithStyle("geas_effect.base")
	MutableComponent line(Component text);
	
	@TextSubSection(skipPath = true)
	Inner inner();
	
	interface Inner
	{
		@LangKey(text = "Absorbs blood and scales magic damage")
		MutableComponent increaseDamageByContainedBlood();
		
		@LangKey(text = "Half health targets are critically hit")
		MutableComponent halfHealthCrits();
	}
	
	default MutableComponent increaseDamageByContainedBlood()
	{
		return this.line(this.inner().increaseDamageByContainedBlood());
	}
	
	default MutableComponent halfHealthCrits()
	{
		return this.line(this.inner().halfHealthCrits());
	}
}

package net.swedz.dreadful_abominations.text;

import net.minecraft.network.chat.MutableComponent;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.LangKeyPattern;
import net.swedz.tesseract.neoforge.lang.annotation.Parsed;

@LangKeyPattern("geas.effect.{}.")
public interface DAGeasEffectText
{
	@LangKey(text = "Your eyes see clearly in the dark")
	MutableComponent darkVision();
	
	@LangKey(text = "Collect blood by biting living creatures with a bottle in hand %s %s")
	MutableComponent vampiricBite(
			@Parsed("boxed.keybind") String keybind,
			@Parsed("boxed.debug_info") float value
	);
	
	default MutableComponent vampiricBite(float value)
	{
		return this.vampiricBite("use", value);
	}
	
	@LangKey(text = "Natural sunlight burns your skin")
	MutableComponent burnInSunlight();
	
	@LangKey(text = "Only blood satiates your hunger")
	MutableComponent onlyBloodFood();
}

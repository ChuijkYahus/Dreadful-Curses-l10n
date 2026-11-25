package net.swedz.dreadful_abominations.text;

import net.minecraft.network.chat.MutableComponent;
import net.swedz.dreadful_abominations.DAKeybinds;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.LangKeyPattern;
import net.swedz.tesseract.neoforge.lang.annotation.Parsed;

@LangKeyPattern("text.effect.{}.")
public interface DAEffectText
{
	@LangKey(text = "Your eyes see clearly in the dark %s")
	MutableComponent darkVision(
			@Parsed("boxed.keybind") String keybind
	);
	
	default MutableComponent darkVision()
	{
		var id = DAKeybinds.TOGGLE_EYES_OF_THE_NIGHT.id();
		return this.darkVision(id.getNamespace() + "." + id.getPath());
	}
	
	@LangKey(text = "Natural sunlight burns your skin")
	MutableComponent burnInSunlight();
	
	@LangKey(text = "Only blood satiates your hunger")
	MutableComponent onlyBloodFood();
	
	@LangKey(text = "Absorbs blood and scales magic damage")
	MutableComponent increaseDamageByContainedBlood();
	
	@LangKey(text = "Half health targets are critically hit")
	MutableComponent halfHealthCrits();
}

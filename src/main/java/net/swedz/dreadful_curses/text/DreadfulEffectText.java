package net.swedz.dreadful_curses.text;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.EntityType;
import net.swedz.dreadful_curses.DreadfulKeybinds;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.LangKeyPattern;
import net.swedz.tesseract.neoforge.lang.annotation.Parsed;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

@LangKeyPattern("text.effect.{}.")
public interface DreadfulEffectText
{
	@LangKey(text = "When Transformed:")
	@WithStyle("geas_header")
	MutableComponent whenTransformed();
	
	@LangKey(text = "When Forsworn:")
	@WithStyle("geas_header")
	MutableComponent whenForsworn();
	
	@LangKey(text = "Lingers on your soul")
	MutableComponent lingersOnYourSoul();
	
	@LangKey(text = "Your eyes see clearly in the dark %s")
	MutableComponent darkVision(
			@Parsed("boxed.keybind") String keybind
	);
	
	default MutableComponent darkVision()
	{
		var id = DreadfulKeybinds.TOGGLE_EYES_OF_THE_NIGHT.id();
		return this.darkVision(id.getNamespace() + "." + id.getPath());
	}
	
	@LangKey(text = "Protected from sunlight")
	MutableComponent protectedFromSunlight();
	
	@LangKey(text = "Natural sunlight burns your skin")
	MutableComponent burnInSunlight();
	
	@LangKey(text = "Only blood satiates your hunger")
	MutableComponent onlyBloodFood();
	
	@LangKey(text = "Your desire for blood grows ever stronger")
	MutableComponent hungerForBloodGrows();
	
	@LangKey(text = "You are undead")
	MutableComponent undead();
	
	@LangKey(text = "Absorbs blood and scales magic damage")
	MutableComponent increaseDamageByContainedBlood();
	
	@LangKey(text = "Half health targets are critically hit")
	MutableComponent halfHealthCrits();
	
	@LangKey(text = "You can transform into a %s %s")
	MutableComponent canTransform(
			EntityType<?> entityType,
			@Parsed("boxed.keybind") String keybind
	);
	
	default MutableComponent canTransform(EntityType<?> entityType)
	{
		var id = DreadfulKeybinds.TOGGLE_TRANSFORMATION.id();
		return this.canTransform(entityType, id.getNamespace() + "." + id.getPath());
	}
	
	@LangKey(text = "Requires %s")
	@WithStyle("geas_requirement")
	MutableComponent requiresGeas(
			GeasEffectType geasType
	);
}

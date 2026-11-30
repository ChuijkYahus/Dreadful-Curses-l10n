package net.swedz.dreadful_curses.text.effect;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.EntityType;
import net.swedz.dreadful_curses.DreadfulKeybinds;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.Parsed;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DreadfulPositiveEffectText
{
	@LangKey(
			value = "malum.effect.positive",
			datagen = false
	)
	@WithStyle("geas_effect.positive")
	MutableComponent line(Component text);
	
	@TextSubSection(skipPath = true)
	Inner inner();
	
	interface Inner
	{
		@LangKey(text = "Your eyes see colorlessly in the dark %s")
		MutableComponent darkVision(
				@Parsed("boxed.keybind") String keybind
		);
		
		default MutableComponent darkVision()
		{
			var id = DreadfulKeybinds.TOGGLE_EYES_OF_THE_NIGHT.id();
			return this.darkVision(id.getNamespace() + "." + id.getPath());
		}
		
		@LangKey(text = "Your eyes see clearly in the dark %s")
		MutableComponent darkVisionImproved(
				@Parsed("boxed.keybind") String keybind
		);
		
		default MutableComponent darkVisionImproved()
		{
			var id = DreadfulKeybinds.TOGGLE_EYES_OF_THE_NIGHT.id();
			return this.darkVisionImproved(id.getNamespace() + "." + id.getPath());
		}
		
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
		
		@LangKey(text = "Protected from sunlight")
		MutableComponent protectedFromSunlight();
	}
	
	default MutableComponent darkVision()
	{
		return this.line(this.inner().darkVision());
	}
	
	default MutableComponent darkVisionImproved()
	{
		return this.line(this.inner().darkVisionImproved());
	}
	
	default MutableComponent canTransform(EntityType<?> entityType)
	{
		return this.line(this.inner().canTransform(entityType));
	}
	
	default MutableComponent protectedFromSunlight()
	{
		return this.line(this.inner().protectedFromSunlight());
	}
}

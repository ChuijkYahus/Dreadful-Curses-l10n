package net.swedz.dreadful_abominations.component.blood;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.model.data.ModelProperty;
import net.swedz.dreadful_abominations.DAComponents;

import java.util.Optional;

public record BloodTierModelData(
		Optional<Holder<BloodTier>> tier
)
{
	public static final ModelProperty<BloodTierModelData> KEY = new ModelProperty<>();
	
	public static BloodTierModelData of(ItemStack stack)
	{
		var tier = stack.get(DAComponents.BLOOD_TIER);
		if(tier == null)
		{
			var container = stack.get(DAComponents.BLOOD_CONTAINER);
			if(container != null)
			{
				tier = container.tier();
			}
		}
		return new BloodTierModelData(Optional.ofNullable(tier));
	}
}

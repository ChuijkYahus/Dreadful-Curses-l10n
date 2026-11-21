package net.swedz.dreadful_abominations.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_abominations.DADamageTypes;
import net.swedz.dreadful_abominations.DreadfulAbominations;

public final class DamageTypeTagDatagenProvider extends DamageTypeTagsProvider
{
	public DamageTypeTagDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), event.getLookupProvider(), DreadfulAbominations.ID, event.getExistingFileHelper());
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DamageTypeTags.NO_KNOCKBACK)
				.add(DADamageTypes.VAMPIRIC_BITE);
		
		this.tag(DamageTypeTags.PANIC_CAUSES)
				.add(DADamageTypes.VAMPIRIC_BITE);
		
		this.tag(DamageTypeTags.IS_PLAYER_ATTACK)
				.add(DADamageTypes.VAMPIRIC_BITE);
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}

package net.swedz.dreadful_abominations;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;

public final class DADamageTypes
{
	public static final ResourceKey<DamageType> VAMPIRIC_BITE = create("vampiric_bite");
	
	private static Holder<DamageType> vampiricBite(RegistryAccess registry)
	{
		return registry.lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(VAMPIRIC_BITE);
	}
	
	public static DamageSource vampiricBite(Entity damager)
	{
		return new DamageSource(vampiricBite(damager.registryAccess()), damager);
	}
	
	private static ResourceKey<DamageType> create(String name)
	{
		return ResourceKey.create(Registries.DAMAGE_TYPE, DreadfulAbominations.id(name));
	}
}

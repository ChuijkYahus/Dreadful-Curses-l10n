package net.swedz.dreadful_curses.item;

import com.sammy.malum.visual_effects.ScreenParticleEffects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.client.MalumlikeRenderHelper;
import net.swedz.dreadful_curses.proxy.DreadfulProxy;
import net.swedz.tesseract.neoforge.proxy.Proxies;
import team.lodestar.lodestone.handlers.screenparticle.ParticleEmitterHandler;
import team.lodestar.lodestone.systems.particle.screen.ScreenParticleHolder;

import java.awt.Color;

public final class EncyclopediaOfCursesItem extends Item implements ParticleEmitterHandler.ItemParticleSupplier
{
	public EncyclopediaOfCursesItem(Properties properties)
	{
		super(properties
				.stacksTo(1)
				.rarity(Rarity.EPIC));
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand)
	{
		player.swing(usedHand);
		if(level.isClientSide())
		{
			var stack = player.getItemInHand(usedHand);
			Proxies.get(DreadfulProxy.class).openEncyclopediaOfCurses();
			return InteractionResultHolder.success(stack);
		}
		return super.use(level, player, usedHand);
	}
	
	@Override
	public void spawnEarlyParticles(ScreenParticleHolder target, Level level, float partialTick, ItemStack stack, float x, float y)
	{
		ScreenParticleEffects.spawnVoidItemScreenParticles(target, level, 1, partialTick);
	}
	
	@Override
	public void spawnLateParticles(ScreenParticleHolder target, Level level, float partialTick, ItemStack stack, float x, float y)
	{
		MalumlikeRenderHelper.spawnSwirlingScreenParticles(target, level, partialTick, 7.5f, new Color(0xCA0D00), new Color(0xCA0D00), true);
	}
}

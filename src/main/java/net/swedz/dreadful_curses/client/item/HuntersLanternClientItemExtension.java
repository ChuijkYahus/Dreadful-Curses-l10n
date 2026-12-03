package net.swedz.dreadful_curses.client.item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public final class HuntersLanternClientItemExtension implements IClientItemExtensions
{
	@Override
	public HumanoidModel.ArmPose getArmPose(
			LivingEntity entity,
			InteractionHand hand,
			ItemStack stack
	)
	{
		if(entity.getUsedItemHand() == hand && entity.getUseItemRemainingTicks() > 0)
		{
			return HumanoidModel.ArmPose.BRUSH;
		}
		return null;
	}
	
	@Override
	public boolean applyForgeHandTransform(
			PoseStack pose,
			LocalPlayer player,
			HumanoidArm arm,
			ItemStack stack,
			float partialTick,
			float equipProcess,
			float swingProcess
	)
	{
		var hand = arm == player.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
		if(player.isUsingItem() && player.getUseItemRemainingTicks() > 0 && player.getUsedItemHand() == hand)
		{
			int side = arm == HumanoidArm.RIGHT ? 1 : -1;
			pose.translate((float) side * 0.56F, -0.52F, -0.72F);
			return true;
		}
		return false;
	}
}

package net.swedz.dreadful_curses.client.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public final class HuntsmansEyeClientItemExtension implements IClientItemExtensions
{
	@Override
	public HumanoidModel.ArmPose getArmPose(
			LivingEntity entity,
			InteractionHand hand,
			ItemStack stack
	)
	{
		if(entity.getUsedItemHand() == hand &&
		   entity.getUseItemRemainingTicks() > 0)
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
		if(player.isUsingItem() &&
		   player.getUseItemRemainingTicks() > 0 &&
		   player.getUsedItemHand() == hand)
		{
			int side = arm == HumanoidArm.RIGHT ? 1 : -1;
			pose.translate((float) side * 0.56f, -0.52f, -0.72f);
			
			pose.translate(side * -0.28f, 0.18f, 0.16f);
			pose.mulPose(Axis.XP.rotationDegrees(-14f));
			pose.mulPose(Axis.YP.rotationDegrees(side * 35.3f));
			pose.mulPose(Axis.ZP.rotationDegrees(side * -9.8f));
			
			float duration = stack.getUseDuration(player);
			float progress = Mth.clamp((duration - (player.getUseItemRemainingTicks() - partialTick + 1)) / duration, 0, 1);
			progress = (progress * progress + progress * 2f) / 3f;
			
			pose.translate(0, 0, progress * 0.04f);
			pose.scale(1, 1, 1 + progress * 0.2f);
			pose.mulPose(Axis.YN.rotationDegrees(side * 45f));
			
			return true;
		}
		return false;
	}
}

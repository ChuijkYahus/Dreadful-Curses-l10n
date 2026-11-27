package net.swedz.dreadful_abominations.book;

import com.mojang.blaze3d.vertex.PoseStack;
import com.sammy.malum.client.screen.codex.helper.CodexRenderHelper;
import com.sammy.malum.client.screen.codex.pages.BookPage;
import com.sammy.malum.client.screen.codex.screens.progression.AbstractProgressionCodexScreen;
import com.sammy.malum.client.screen.codex.screens.progression.ProgressionScreenHolder;
import com.sammy.malum.registry.common.MalumSoundEvents;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import org.lwjgl.opengl.GL11;

import java.awt.Color;

import static com.sammy.malum.client.screen.codex.helper.CodexRenderHelper.*;
import static org.lwjgl.opengl.GL11C.*;

public final class CurseProgressionScreen extends AbstractProgressionCodexScreen
{
	private static final ResourceLocation FRAME_TEXTURE = DreadfulAbominations.id("textures/gui/book/cursed_frame.png");
	
	public static final ProgressionScreenHolder<CurseProgressionScreen> SCREEN = new ProgressionScreenHolder<>(CurseProgressionScreen::new, MalumSoundEvents.ARCANA_TRANSITION_EVIL);
	
	private CurseProgressionScreen()
	{
		super(MalumSoundEvents.ARCANA_SWEETENER_EVIL, 1024, 768);
	}
	
	@Override
	public void setupEntries()
	{
		BookPage.isVoidThemed = true;
		
		for(var entry : CursedBookPages.values())
		{
			this.addEntry(
					entry.identifier(),
					entry.x(),
					entry.y(),
					entry::build
			);
		}
		
		BookPage.isVoidThemed = false;
	}
	
	/// Copied from {@link AbstractProgressionCodexScreen} so that the frame texture can be different.
	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks)
	{
		this.renderBackground(graphics, mouseX, mouseY, partialTicks);
		for(Renderable renderable : this.renderables)
		{
			renderable.render(graphics, mouseX, mouseY, partialTicks);
		}
		
		int guiLeft = getGuiLeft();
		int guiTop = getGuiTop();
		PoseStack poseStack = graphics.pose();
		
		renderBackground(poseStack);
		GL11.glEnable(GL_SCISSOR_TEST);
		constrictEntryRendering();
		
		float delta = minecraft.getTimer().getGameTimeDeltaPartialTick(true);
		var x = Mth.lerp(delta, oldObjectXOffset, objectXOffset);
		var y = Mth.lerp(delta, oldObjectYOffset, objectYOffset);
		float objectX = guiLeft + BOOK_INSIDE_WIDTH / 2f + x;
		float objectY = guiTop + BOOK_INSIDE_HEIGHT / 2f + y;
		progressionObjects.renderObjects(this, graphics, objectX, objectY, mouseX, mouseY, partialTicks);
		GL11.glDisable(GL_SCISSOR_TEST);
		
		if(voidFadeoutTimer > 0)
		{
			CodexRenderHelper.renderTransitionFade(this, poseStack);
		}
		renderFade(poseStack);
		renderTexture(FRAME_TEXTURE, poseStack, guiLeft, guiTop, 400, 0, 0, BOOK_WIDTH, BOOK_HEIGHT);
		progressionObjects.renderObjectsLate(this, graphics, mouseX, mouseY, partialTicks);
		doLateRendering();
	}
	
	@Override
	public void renderBackground(PoseStack pose)
	{
		this.renderBackground(pose, DreadfulAbominations.id("textures/gui/book/cursed_background.png"), 0.2f, 0.2f);
	}
	
	@Override
	public Color getOutlineColor()
	{
		return new Color(255, 0, 0);
	}
}

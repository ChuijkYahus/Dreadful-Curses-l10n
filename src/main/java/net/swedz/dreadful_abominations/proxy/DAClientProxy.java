package net.swedz.dreadful_abominations.proxy;

import com.sammy.malum.client.screen.codex.screens.progression.ProgressionScreenHolder;
import net.swedz.dreadful_abominations.book.CurseProgressionScreen;
import net.swedz.tesseract.neoforge.proxy.ProxyEntrypoint;
import net.swedz.tesseract.neoforge.proxy.ProxyEnvironment;

@ProxyEntrypoint(environment = ProxyEnvironment.CLIENT)
public class DAClientProxy extends DAProxy
{
	@Override
	public void openEncyclopediaOfCurses()
	{
		var before = ProgressionScreenHolder.mostRecentScreen;
		CurseProgressionScreen.SCREEN.openCodexViaItem(true);
		ProgressionScreenHolder.mostRecentScreen = before;
	}
}

package net.swedz.dreadful_curses.proxy;

import com.sammy.malum.client.screen.codex.screens.progression.ProgressionScreenHolder;
import net.swedz.dreadful_curses.book.CurseProgressionScreen;
import net.swedz.tesseract.neoforge.proxy.ProxyEntrypoint;
import net.swedz.tesseract.neoforge.proxy.ProxyEnvironment;

@ProxyEntrypoint(environment = ProxyEnvironment.CLIENT)
public class DreadfulClientProxy extends DreadfulProxy
{
	@Override
	public void openEncyclopediaOfCurses()
	{
		var before = ProgressionScreenHolder.mostRecentScreen;
		CurseProgressionScreen.SCREEN.openCodexViaItem(true);
		ProgressionScreenHolder.mostRecentScreen = before;
	}
}

package net.swedz.dreadful_abominations.proxy;

import net.swedz.tesseract.neoforge.proxy.Proxy;
import net.swedz.tesseract.neoforge.proxy.ProxyEntrypoint;

@ProxyEntrypoint
public class DAProxy implements Proxy
{
	public void openEncyclopediaOfCurses()
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
}

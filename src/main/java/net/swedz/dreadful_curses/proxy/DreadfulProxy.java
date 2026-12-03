package net.swedz.dreadful_curses.proxy;

import net.minecraft.world.entity.LivingEntity;
import net.swedz.tesseract.neoforge.proxy.Proxy;
import net.swedz.tesseract.neoforge.proxy.ProxyEntrypoint;

@ProxyEntrypoint
public class DreadfulProxy implements Proxy
{
	public void openEncyclopediaOfCurses()
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
	
	public void startUseHuntersLanternSound(LivingEntity entity)
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
	
	public void finishUseHuntersLanternSound(LivingEntity entity)
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
}

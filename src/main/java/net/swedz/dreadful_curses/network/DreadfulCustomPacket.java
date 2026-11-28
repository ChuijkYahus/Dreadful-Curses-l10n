package net.swedz.dreadful_curses.network;

import net.swedz.tesseract.neoforge.packet.CustomPacket;

public interface DreadfulCustomPacket extends CustomPacket
{
	@Override
	default Type<DreadfulCustomPacket> type()
	{
		return DreadfulPackets.getType(this.getClass());
	}
}
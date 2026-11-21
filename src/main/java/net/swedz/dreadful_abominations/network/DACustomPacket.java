package net.swedz.dreadful_abominations.network;

import net.swedz.tesseract.neoforge.packet.CustomPacket;

public interface DACustomPacket extends CustomPacket
{
	@Override
	default Type<DACustomPacket> type()
	{
		return DAPackets.getType(this.getClass());
	}
}
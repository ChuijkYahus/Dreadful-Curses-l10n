package net.swedz.dreadful_curses;

import net.swedz.tesseract.neoforge.registry.SortOrder;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface DreadfulSortOrder
{
	SortOrder BOOK          = new SortOrder(0);
	SortOrder GEAR          = new SortOrder(1);
	SortOrder SHIFTERS_BANE = new SortOrder(2);
	SortOrder RESOURCES     = new SortOrder(3);
}

package net.swedz.dreadful_abominations;

import net.swedz.tesseract.neoforge.registry.SortOrder;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface DASortOrder
{
	SortOrder BOOK      = new SortOrder(0);
	SortOrder GEAR      = new SortOrder(1);
	SortOrder RESOURCES = new SortOrder(2);
}

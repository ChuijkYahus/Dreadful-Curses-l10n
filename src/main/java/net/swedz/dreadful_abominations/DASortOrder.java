package net.swedz.dreadful_abominations;

import net.swedz.tesseract.neoforge.registry.SortOrder;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface DASortOrder
{
	SortOrder GEAR      = new SortOrder(0);
	SortOrder RESOURCES = new SortOrder(1);
}

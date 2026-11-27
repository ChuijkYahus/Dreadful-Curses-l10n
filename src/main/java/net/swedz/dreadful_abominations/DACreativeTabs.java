package net.swedz.dreadful_abominations;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_abominations.component.blood.BloodTier;
import net.swedz.dreadful_abominations.item.BloodBottleItem;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;

import java.util.Comparator;
import java.util.function.Supplier;

public final class DACreativeTabs
{
	private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DreadfulAbominations.ID);
	
	public static final Supplier<CreativeModeTab> CREATIVE_TAB = CREATIVE_MODE_TABS.register(
			DreadfulAbominations.ID,
			() -> CreativeModeTab.builder()
					.title(Component.translatable(DreadfulAbominations.id(DreadfulAbominations.ID).toLanguageKey("itemGroup")))
					.icon(() -> DAGeasa.SANGUINE_CURSE.get().getDummyCreativeStack())
					.displayItems((params, output) ->
					{
						Comparator<ItemHolder> compareBySortOrder = Comparator.comparing(ItemHolder::sortOrder);
						Comparator<ItemHolder> compareByName = Comparator.comparing((i) -> i.identifier().id());
						DAItems.values().stream()
								.sorted(compareBySortOrder.thenComparing(compareByName))
								.<ItemStack>mapMulti((item, stream) ->
								{
									if(item.asItem() instanceof BloodBottleItem)
									{
										params.holders().lookupOrThrow(BloodTier.KEY)
												.listElements()
												.sorted(Comparator.comparing((tier) -> tier.value().damageAdditional()))
												.map((tier) ->
												{
													var stack = new ItemStack(item);
													stack.set(DAComponents.BLOOD_TIER, tier);
													item.asItem().verifyComponentsAfterLoad(stack);
													return stack;
												})
												.forEach(stream);
									}
									else
									{
										stream.accept(item.asItem().getDefaultInstance());
									}
								})
								.forEach(output::accept);
						
						for(var geasHolder : DAGeasa.values())
						{
							var type = geasHolder.get();
							output.accept(type.getDummyCreativeStack());
						}
					})
					.build()
	);
	
	public static void init(IEventBus bus)
	{
		CREATIVE_MODE_TABS.register(bus);
	}
}

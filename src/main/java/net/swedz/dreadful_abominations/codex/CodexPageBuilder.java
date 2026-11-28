package net.swedz.dreadful_abominations.codex;

import com.google.common.collect.Maps;
import com.sammy.malum.client.screen.codex.pages.BookPage;
import com.sammy.malum.client.screen.codex.pages.recipe.SoulBindingPage;
import com.sammy.malum.client.screen.codex.pages.recipe.SpiritInfusionPage;
import com.sammy.malum.client.screen.codex.pages.text.GeasInfoPage;
import com.sammy.malum.client.screen.codex.pages.text.HeadlineTextItemPage;
import com.sammy.malum.client.screen.codex.pages.text.HeadlineTextPage;
import com.sammy.malum.client.screen.codex.pages.text.TextPage;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.tesseract.api.Assert;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class CodexPageBuilder
{
	private final CodexEntryBuilder parent;
	private final int               index;
	
	private final Map<String, String> datagenEntries = Maps.newHashMap();
	
	private Supplier<List<BookPage>> pages;
	
	public CodexPageBuilder(CodexEntryBuilder parent, int index)
	{
		this.parent = parent;
		this.index = index;
	}
	
	private String identifier()
	{
		return parent.id();
	}
	
	private void headlineDatagen(String headline, String text)
	{
		datagenEntries.put(BookPage.HEADLINE + "." + this.identifier(), headline);
	}
	
	private void textDatagen(String text)
	{
		datagenEntries.put(BookPage.TEXT + "." + this.identifier() + "." + index, text);
	}
	
	public CodexPageBuilder headlineRaw(String headline, ItemStack item, String text)
	{
		pages = () -> List.of(new HeadlineTextItemPage(headline, text, item));
		return this;
	}
	
	public CodexPageBuilder headline(String headline, Supplier<ItemStack> item, String text)
	{
		this.headlineDatagen(headline, text);
		this.textDatagen(text);
		pages = () -> List.of(new HeadlineTextItemPage(this.identifier(), this.identifier() + "." + index, item.get()));
		return this;
	}
	
	public CodexPageBuilder headline(String headline, ItemStack item, String text)
	{
		return this.headline(headline, () -> item, text);
	}
	
	public CodexPageBuilder headline(String headline, ItemLike item, String text)
	{
		return this.headline(headline, item.asItem().getDefaultInstance(), text);
	}
	
	public CodexPageBuilder headline(String headline, String text)
	{
		this.headlineDatagen(headline, text);
		this.textDatagen(text);
		pages = () -> List.of(new HeadlineTextPage(this.identifier(), this.identifier() + "." + index));
		return this;
	}
	
	public CodexPageBuilder text(String text)
	{
		this.textDatagen(text);
		pages = () -> List.of(new TextPage(this.identifier() + "." + index));
		return this;
	}
	
	public CodexPageBuilder geas(Holder<GeasEffectType> geas, String positives, String negatives)
	{
		datagenEntries.put(geas.value().getDetailedPros(), positives);
		datagenEntries.put(geas.value().getDetailedCons(), negatives);
		pages = () -> List.of(
				SoulBindingPage.fromGeas(geas),
				new GeasInfoPage(geas)
		);
		return this;
	}
	
	public CodexPageBuilder recipeSpiritInfusion(ItemLike item)
	{
		pages = () -> List.of(SpiritInfusionPage.fromOutput(item.asItem()));
		return this;
	}
	
	public CodexEntryBuilder end()
	{
		Assert.notNull(pages, "Page has not been configured");
		parent.includePage(this);
		return parent;
	}
	
	public void includeDatagen()
	{
		datagenEntries.forEach(LanguageDatagenProvider::include);
	}
	
	List<BookPage> build()
	{
		return pages.get();
	}
}

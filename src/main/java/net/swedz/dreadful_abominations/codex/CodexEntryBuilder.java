package net.swedz.dreadful_abominations.codex;

import com.google.common.collect.Lists;
import com.sammy.malum.client.screen.codex.PlacedBookEntryBuilder;
import com.sammy.malum.client.screen.codex.PlacedEntryAcceptor;
import com.sammy.malum.client.screen.codex.WidgetDesignType;
import com.sammy.malum.client.screen.codex.objects.progression.ProgressionEntryObject;
import com.sammy.malum.client.screen.codex.pages.BookPage;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.swedz.dreadful_abominations.DreadfulAbominations;
import net.swedz.dreadful_abominations.datagen.client.provider.LanguageDatagenProvider;

import java.util.List;
import java.util.function.Consumer;

public final class CodexEntryBuilder
{
	private final String id;
	
	private Consumer<PlacedBookEntryBuilder> configuration;
	
	private final String title;
	private final String description;
	
	private final int x;
	private final int y;
	
	private final List<CodexPageBuilder> pages = Lists.newArrayList();
	
	public CodexEntryBuilder(String id, ItemStack icon, String title, String description, int x, int y, boolean origin)
	{
		this.id = DreadfulAbominations.ID + "." + id;
		this.title = title;
		this.description = description;
		this.x = x;
		this.y = y;
		this.configureWidget((widget) ->
		{
			if(origin)
			{
				widget.setOrigin();
			}
			widget.setIcon(icon);
		});
	}
	
	public CodexEntryBuilder(String id, ItemLike icon, String title, String description, int x, int y, boolean origin)
	{
		this(id, icon.asItem().getDefaultInstance(), title, description, x, y, origin);
	}
	
	public CodexEntryBuilder(Holder<GeasEffectType> geas, String title, String description, int x, int y, boolean origin)
	{
		this(geas.value().getRegistryName().getPath(), geas.value().createDefaultStack(), title, description, x, y, origin);
	}
	
	String id()
	{
		return id;
	}
	
	public CodexEntryBuilder configure(Consumer<PlacedBookEntryBuilder> configure)
	{
		configuration = configuration == null ? configure : configuration.andThen(configure);
		return this;
	}
	
	public CodexEntryBuilder configureWidget(Consumer<ProgressionEntryObject> configure)
	{
		return this.configure((builder) -> builder.configureWidget(configure));
	}
	
	public CodexEntryBuilder withTitleStyle(Style style)
	{
		return this.configure((builder) -> builder.withTitleStyle(style::applyTo));
	}
	
	public CodexEntryBuilder design(WidgetDesignType design, WidgetDesignType.FrameType frame, WidgetDesignType.FillingType filling)
	{
		return this.configureWidget((widget) -> widget.setDesign(design, frame, filling));
	}
	
	public CodexPageBuilder addPage()
	{
		return new CodexPageBuilder(this, pages.size() + 1);
	}
	
	void includePage(CodexPageBuilder page)
	{
		pages.add(page);
	}
	
	public void includeDatagen()
	{
		LanguageDatagenProvider.include("malum.gui.book.entry." + id, title);
		LanguageDatagenProvider.include("malum.gui.book.entry." + id + ".description", description);
		pages.forEach(CodexPageBuilder::includeDatagen);
	}
	
	public void build(PlacedEntryAcceptor book)
	{
		book.addEntry(
				id,
				x,
				y,
				(builder) ->
				{
					if(configuration != null)
					{
						configuration.accept(builder);
					}
					this.buildPages().forEach(builder::addPage);
				}
		);
	}
	
	private List<BookPage> buildPages()
	{
		return pages.stream().flatMap((page) -> page.build().stream()).toList();
	}
}

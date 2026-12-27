package net.numerikal.meo.client.compat.rei.custom;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.numerikal.meo.MEO;
import net.numerikal.meo.compat.rei.MEOREICommon;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.LinkedList;
import java.util.List;

public class CarpenterBenchCategory implements DisplayCategory<Display> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/container/carpenter_bench_gui.png");

    @Override
    public CategoryIdentifier<? extends Display> getCategoryIdentifier() {
        return MEOREICommon.CARPENTER_BENCH;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("menu.meo.carpenter_bench");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(MEOBlocks.CARPENTER_BENCH_BASE.asItem().getDefaultInstance());
    }


    @Override
    public List<Widget> setupDisplay(Display display, Rectangle bounds) {
        List<Widget> widgets = new LinkedList<>();

        Point startPoint = new Point(
                bounds.getCenterX() - 87,
                bounds.getCenterY() - 35
        );

        widgets.add(Widgets.createTexturedWidget(
                TEXTURE,
                new Rectangle(startPoint.x, startPoint.y, 168, 70)
        ));

        for (int i = 0; i < 6; i++) {
            int x = startPoint.x + 5 + 18 * i;
            int y = startPoint.y + 27;

            widgets.add(Widgets.createSlot(new Point(x, y))
                    .entries(display.getInputEntries().get(i))
                    .markInput());
        }

        widgets.add(Widgets.createSlot(
                new Point(startPoint.x + 143, startPoint.y + 27)
        ).entries(display.getOutputEntries().getFirst()).markOutput().disableBackground());

        ItemStack result = display.getOutputEntries().getFirst().getFirst().castValue();
        Item itemDisplay = Items.AIR;
        if (result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_AXE))
            itemDisplay = MEOItems.FLINT_HATCHET;
        else if (result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_PICKAXE))
            itemDisplay = MEOItems.FLINT_PICK;
        else if (result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_SHOVEL))
            itemDisplay = MEOItems.FLINT_SPADE;
        else if (result.is(MEOTags.Items.STUMP_CRAFTING_REQUIRES_SWORD))
            itemDisplay = MEOItems.FLINT_KNIFE;

        if (itemDisplay != Items.AIR)
            widgets.add(Widgets.createSlot(
                        new Point(startPoint.x + 92, startPoint.y + 10)
                ).entries(List.of(EntryStacks.of(itemDisplay)))
                .disableBackground());
        return widgets;
    }


    @Override
    public int getDisplayHeight() {
        return 80;
    }
}

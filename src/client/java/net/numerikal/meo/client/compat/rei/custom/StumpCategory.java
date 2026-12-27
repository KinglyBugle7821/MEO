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
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.numerikal.meo.MEO;
import net.numerikal.meo.compat.rei.MEOREICommon;
import net.numerikal.meo.compat.rei.custom.StumpDisplay;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.LinkedList;
import java.util.List;

public class StumpCategory implements DisplayCategory<Display> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/container/stump_gui.png");

    @Override
    public CategoryIdentifier<? extends Display> getCategoryIdentifier() {
        return MEOREICommon.STUMP;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("menu.meo.stump");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(MEOBlocks.OAK_STUMP.asItem().getDefaultInstance());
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

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int x = startPoint.x + 30 + 18 * col;
                int y = startPoint.y + 9 + 18 * row;

                int index = (2 - row) * 3 + col;

                widgets.add(Widgets.createSlot(new Point(x, y))
                        .entries(display.getInputEntries().get(index))
                        .markInput());
            }
        }

        widgets.add(Widgets.createSlot(
                new Point(startPoint.x + 124, startPoint.y + 27)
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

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
import net.minecraft.world.level.block.Blocks;
import net.numerikal.meo.MEO;
import net.numerikal.meo.compat.rei.MEOREICommon;

import java.util.LinkedList;
import java.util.List;

public class KnappingCategory implements DisplayCategory<Display> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/container/knapping_gui.png");

    @Override
    public CategoryIdentifier<? extends Display> getCategoryIdentifier() {
        return MEOREICommon.KNAPPING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("menu.meo.knapping");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(Blocks.STONE.asItem().getDefaultInstance());
    }

    @Override
    public List<Widget> setupDisplay(Display display, Rectangle bounds) {
        List<Widget> widgets = new LinkedList<>();
        Point startPoint = new Point(bounds.getCenterX() - 87, bounds.getCenterY() - 35);

        widgets.add(Widgets.createTexturedWidget(TEXTURE, new Rectangle(startPoint.x, startPoint.y, 176, 81)));

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 31, startPoint.y + 31))
                .entries(display.getInputEntries().get(0)).markInput());
        widgets.add(Widgets.createLabel(new Point(startPoint.x + 40, startPoint.y + 51), Component.translatable("tooltip.meo.left_hand")));

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 129, startPoint.y + 31))
                .entries(display.getInputEntries().get(1)).markInput());
        widgets.add(Widgets.createLabel(new Point(startPoint.x + 136, startPoint.y + 51), Component.translatable("tooltip.meo.right_hand")));

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 78, startPoint.y + 10))
                .entries(display.getOutputEntries().getFirst()).markOutput());

        return widgets;
    }

    @Override
    public int getDisplayHeight() {
        return 80;
    }
}

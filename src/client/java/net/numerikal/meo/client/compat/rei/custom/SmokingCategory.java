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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.CampfireBlock;
import net.numerikal.meo.compat.rei.MEOREICommon;
import net.numerikal.meo.registry.block.MEOBlocks;

import java.util.LinkedList;
import java.util.List;

public class SmokingCategory implements DisplayCategory<Display> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/container/smoking_gui.png");

    @Override
    public CategoryIdentifier<? extends Display> getCategoryIdentifier() {
        return MEOREICommon.SMOKING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("menu.meo.smoking");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(MEOBlocks.CAMPFIRE_BASE.asItem().getDefaultInstance());
    }

    @Override
    public List<Widget> setupDisplay(Display display, Rectangle bounds) {
        List<Widget> widgets = new LinkedList<>();
        Point startPoint = new Point(bounds.getCenterX() - 87, bounds.getCenterY() - 35);

        widgets.add(Widgets.createTexturedWidget(TEXTURE, new Rectangle(startPoint.x, startPoint.y, 168, 73)));

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 77, startPoint.y + 48))
                .entries(display.getInputEntries().getFirst()).markInput());

        widgets.add(Widgets.createSlot(new Point(startPoint.x + 77, startPoint.y + 9))
                .entries(display.getOutputEntries().getFirst()).markOutput());

        return widgets;
    }

    @Override
    public int getDisplayHeight() {
        return 80;
    }
}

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
import net.numerikal.meo.MEO;
import net.numerikal.meo.compat.rei.MEOREICommon;
import net.numerikal.meo.compat.rei.custom.BowlMixingDisplay;
import net.numerikal.meo.registry.block.MEOBlocks;

import java.util.LinkedList;
import java.util.List;

public class BowlMixingCategory implements DisplayCategory<Display> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/container/bowl_mixing_gui.png");
    public static final Identifier WATER_TEXTURE = MEO.id("textures/gui/sprites/container/water_still_still.png");

    @Override
    public CategoryIdentifier<? extends Display> getCategoryIdentifier() {
        return MEOREICommon.BOWL_MIXING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("menu.meo.bowl_mixing");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(MEOBlocks.CLAY_BOWL.asItem().getDefaultInstance());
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

        if (display instanceof BowlMixingDisplay bowlMixingDisplay) {
            if (bowlMixingDisplay.needsWater()) {
                widgets.add(Widgets.createTexturedWidget(
                        WATER_TEXTURE,
                        new Rectangle(startPoint.x + 75, startPoint.y + 7, 16, 16)
                ));
            }
        }

        for (int i = 0; i < 3; i++) {
            int x = startPoint.x + 31;
            int y = startPoint.y + 6 + 21 * i;

            widgets.add(Widgets.createSlot(new Point(x, y))
                    .entries(display.getInputEntries().get(i))
                    .markInput());
        }

        widgets.add(Widgets.createSlot(
                new Point(startPoint.x + 120, startPoint.y + 27)
        ).entries(display.getOutputEntries().getFirst()).markOutput().disableBackground());

        return widgets;
    }
}

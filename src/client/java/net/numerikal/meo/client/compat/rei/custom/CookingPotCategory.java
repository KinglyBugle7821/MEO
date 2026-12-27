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
import net.numerikal.meo.compat.rei.custom.CookingPotDisplay;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.LinkedList;
import java.util.List;

public class CookingPotCategory implements DisplayCategory<Display> {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/container/cooking_pot_gui.png");
    public static final Identifier WATER_TEXTURE = MEO.id("textures/gui/sprites/container/water_still_still.png");

    @Override
    public CategoryIdentifier<? extends Display> getCategoryIdentifier() {
        return MEOREICommon.COOKING_POT;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("menu.meo.cooking_pot");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(MEOBlocks.CLAY_COOKING_POT.asItem().getDefaultInstance());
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

        if (display instanceof CookingPotDisplay cookingPotDisplay) {
            if (cookingPotDisplay.needsWater()) {
                widgets.add(Widgets.createTexturedWidget(
                        WATER_TEXTURE,
                        new Rectangle(startPoint.x + (cookingPotDisplay.needsSalt() ? 83 : 89), startPoint.y + 7, 16, 16)
                ));
            }
            if (cookingPotDisplay.needsSalt()) {
                widgets.add(Widgets.createSlot(new Point(startPoint.x + (cookingPotDisplay.needsWater() ? 101 : 83), startPoint.y + 7))
                        .entries(List.of(EntryStacks.of(MEOItems.TABLE_SALT)))
                        .disableBackground());
            }
        }

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 2; col++) {
                int x = startPoint.x + 35 + 20 * col;
                int y = startPoint.y + 7 + 20 * row;

                int index = row * 2 + col;

                widgets.add(Widgets.createSlot(new Point(x, y))
                        .entries(display.getInputEntries().get(index))
                        .markInput());
            }
        }

        widgets.add(Widgets.createSlot(
                new Point(startPoint.x + 123, startPoint.y + 28)
        ).entries(display.getOutputEntries().getFirst()).markOutput().disableBackground());

        return widgets;
    }
}

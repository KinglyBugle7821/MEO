package net.numerikal.meo.client.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.screen.widget.InjuriesWidget;

public class InjuryScreen extends Screen {
    public static final Identifier INJURY_BACKGROUND = MEO.id("textures/gui/injury_bg.png");

    public InjuryScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {
        this.addRenderableWidget(new InjuriesWidget(0, 0, this.width, this.height));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int bgTextureDimension = 256;

        int selectionWidth = 149, selectionHeight = 167;

        int x = width / 2 - selectionWidth / 2;
        int y = height / 2 - selectionHeight / 2;
        graphics.blit(RenderPipelines.GUI_TEXTURED, INJURY_BACKGROUND, x, y, 0, 0, selectionWidth, selectionHeight, bgTextureDimension, bgTextureDimension);
        super.extractRenderState(graphics, mouseX, mouseY, a);
    }
}

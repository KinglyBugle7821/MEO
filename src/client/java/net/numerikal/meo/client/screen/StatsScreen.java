package net.numerikal.meo.client.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.screen.widget.*;

public class StatsScreen extends Screen {
    public static final Identifier STATS_BACKGROUND = MEO.id("textures/gui/stats_bg.png");

    public StatsScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {
        this.addRenderableWidget(new InjuriesWidget(this.width, this.height));
        this.addRenderableWidget(new HydrationWidget(this.width, this.height));
        this.addRenderableWidget(new TemperatureWidget(this.width, this.height));
        this.addRenderableWidget(new NutritionWidget(this.width, this.height));
        this.addRenderableWidget(new StaminaWidget(this.width, this.height));
        this.addRenderableWidget(new FatigueWidget(this.width, this.height));
        this.addRenderableWidget(new InjuryInfoWidget(this.width, this.height));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int bgTextureDimension = 256;

        int selectionDimension = 167;

        int x = width / 2 - selectionDimension / 2;
        int y = height / 2 - selectionDimension / 2;
        graphics.blit(RenderPipelines.GUI_TEXTURED, STATS_BACKGROUND, x, y, 0, 0, selectionDimension, selectionDimension, bgTextureDimension, bgTextureDimension);
        super.extractRenderState(graphics, mouseX, mouseY, a);
    }
}

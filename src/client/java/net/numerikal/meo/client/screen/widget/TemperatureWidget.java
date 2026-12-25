package net.numerikal.meo.client.screen.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class TemperatureWidget extends AbstractWidget {
    private static final Identifier THERMOMETER = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/thermometer_and_stamina.png");

    public TemperatureWidget(int width, int height) {
        super(0, 0, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();

        int width = client.getWindow().getGuiScaledWidth();
        int height = client.getWindow().getGuiScaledHeight();

        Player player = client.player;
        if (player == null) return;

        float playerTemperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37f);

        int temperatureBaseWidth = 9, temperatureBaseHeight = 26;
        int temperatureBaseX = width / 2 - temperatureBaseWidth / 2 + 60;
        int temperatureBaseY = height / 2 - temperatureBaseHeight / 2 - 55;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                THERMOMETER,
                temperatureBaseX, temperatureBaseY,
                111, 10,
                10, 36,
                139, 49
        );

        if (playerTemperature <= 34.5f)
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER,
                    temperatureBaseX + 1, temperatureBaseY - 2,
                    86, 8,
                    23, 30,
                    139, 49
            );
        else if (playerTemperature > 34.5f && playerTemperature <= 36.5f)
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER,
                    temperatureBaseX + 1, temperatureBaseY,
                    65, 10,
                    9, 26,
                    139, 49
            );
        else if (playerTemperature > 36.5f && playerTemperature <= 38.0f)
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER,
                    temperatureBaseX, temperatureBaseY,
                    44, 10,
                    9, 26,
                    139, 49
            );
        else if (playerTemperature > 38.0f && playerTemperature < 39.5f)
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER,
                    temperatureBaseX, temperatureBaseY,
                    23, 10,
                    9, 26,
                    139, 49
            );
        else if (playerTemperature >= 39.5f)
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    THERMOMETER,
                    temperatureBaseX, temperatureBaseY - 10,
                    0,0,
                    16, 36,
                    139, 49
            );
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}

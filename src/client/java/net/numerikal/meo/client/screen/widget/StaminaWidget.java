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

public class StaminaWidget extends AbstractWidget {
    private static final Identifier ENERGY_BAR = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/energy_bar.png");
    private static final Identifier ENERGY_BAR_EMPTY = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/energy_bar_empty.png");
    public StaminaWidget(int width, int height) {
        super(0, 0, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();

        Player player = client.player;
        if (player == null || !visible) return;
        float stamina = player.getAttachedOrElse(MEOAttachments.STAMINA, 1F);

        int energyBarWidth = 20;
        int energyBarHeight = 22;

        int energyBarX = width / 2 - energyBarWidth / 2 + 33;
        int energyBarY = height / 2 - energyBarHeight / 2 - 20;

        int barWidth = 20;
        int barHeight = 22;

        int filledHeight = Math.round(stamina * barHeight);
        int emptyHeight = barHeight - filledHeight;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                ENERGY_BAR_EMPTY,
                energyBarX, energyBarY,
                0, 0,
                barWidth, barHeight,
                barWidth, barHeight
        );

        if (filledHeight > 0) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    ENERGY_BAR,
                    energyBarX, energyBarY + emptyHeight,
                    0, emptyHeight,
                    barWidth, filledHeight,
                    barWidth, barHeight
            );
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}

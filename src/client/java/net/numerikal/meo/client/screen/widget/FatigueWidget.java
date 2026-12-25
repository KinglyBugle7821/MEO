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

public class FatigueWidget extends AbstractWidget {
    private static final Identifier FATIGUE_BAR = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/fatigue_bar.png");
    private static final Identifier FATIGUE_BAR_EMPTY = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/fatigue_bar_empty.png");
    public FatigueWidget(int width, int height) {
        super(0, 0, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();

        Player player = client.player;
        if (player == null || !visible) return;

        float fatigue = player.getAttachedOrElse(MEOAttachments.FATIGUE, 0f);
        int fatigueBarWidth = 22;
        int fatigueBarHeight = 22;

        int fatigueBarX = width / 2 - fatigueBarWidth / 2 + 63;
        int fatigueBarY = height / 2 - fatigueBarHeight / 2 - 20;

        int barWidth = 22;
        int barHeight = 22;

        int filledHeight = Math.round(fatigue * barHeight);
        int emptyHeight = barHeight - filledHeight;
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                FATIGUE_BAR_EMPTY,
                fatigueBarX, fatigueBarY,
                0, 0,
                barWidth, barHeight,
                barWidth, barHeight
        );

        if (filledHeight > 0) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    FATIGUE_BAR,
                    fatigueBarX, fatigueBarY + emptyHeight,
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

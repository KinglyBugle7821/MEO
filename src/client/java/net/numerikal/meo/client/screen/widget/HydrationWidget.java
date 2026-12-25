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

public class HydrationWidget extends AbstractWidget {
    private static final Identifier HYDRATION_EMPTY = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/hydration_empty.png");
    private static final Identifier HYDRATION_FILLED = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/hydration_filled.png");
    private static final int TEXTURE_SIZE = 31;
    private static final int DISPLAY_SIZE = 23;

    public HydrationWidget(int width, int height) {
        super(0, 0, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();

        Player player = client.player;
        if (player == null) return;

        float hydration = Math.clamp(player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0F), 0.0F, 1.0F);

        int barDimension = TEXTURE_SIZE;

        int barX = width / 2 - barDimension / 2 + 36;
        int barY = height / 2 - barDimension / 2 - 50;

        for (int displayY = 0; displayY < DISPLAY_SIZE; displayY++) {
            for (int displayX = 0; displayX < DISPLAY_SIZE; displayX++) {
                int sourceX = Math.min(TEXTURE_SIZE - 1,
                        (int) ((displayX + 0.5) * TEXTURE_SIZE / DISPLAY_SIZE));
                int sourceY = Math.min(TEXTURE_SIZE - 1,
                        (int) ((displayY + 0.5) * TEXTURE_SIZE / DISPLAY_SIZE));

                graphics.blit(RenderPipelines.GUI_TEXTURED, HYDRATION_EMPTY,
                        barX + displayX, barY + displayY,
                        sourceX, sourceY, 1, 1, TEXTURE_SIZE, TEXTURE_SIZE);

                double progress = perimeterProgress(sourceX + 0.5, sourceY + 0.5);
                if (progress < hydration) {
                    graphics.blit(RenderPipelines.GUI_TEXTURED, HYDRATION_FILLED,
                            barX + displayX, barY + displayY,
                            sourceX, sourceY, 1, 1,
                            TEXTURE_SIZE, TEXTURE_SIZE);
                }
            }
        }
    }
    private static double perimeterProgress(double x, double y) {
        double center = TEXTURE_SIZE / 2.0;
        double radius = TEXTURE_SIZE * 0.44;

        double[][] vertices = new double[5][2];
        for (int i = 0; i < vertices.length; i++) {
            double angle = -Math.PI / 2.0 + i * Math.PI * 2.0 / 5.0;
            vertices[i][0] = center + Math.cos(angle) * radius;
            vertices[i][1] = center + Math.sin(angle) * radius;
        }

        double bestDistanceSquared = Double.POSITIVE_INFINITY;
        double bestProgress = 0.0;
        for (int edge = 0; edge < vertices.length; edge++) {
            double x1 = vertices[edge][0];
            double y1 = vertices[edge][1];
            double x2 = vertices[(edge + 1) % vertices.length][0];
            double y2 = vertices[(edge + 1) % vertices.length][1];
            double dx = x2 - x1;
            double dy = y2 - y1;
            double lengthSquared = dx * dx + dy * dy;
            double t = Math.clamp(((x - x1) * dx + (y - y1) * dy) / lengthSquared, 0.0, 1.0);
            double nearestX = x1 + t * dx;
            double nearestY = y1 + t * dy;
            double distanceX = x - nearestX;
            double distanceY = y - nearestY;
            double distanceSquared = distanceX * distanceX + distanceY * distanceY;

            if (distanceSquared < bestDistanceSquared) {
                bestDistanceSquared = distanceSquared;
                bestProgress = (edge + t) / vertices.length;
            }
        }
        return bestProgress;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}

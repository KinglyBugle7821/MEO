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

public class NutritionWidget extends AbstractWidget {
    public static final Identifier NUTRITION_BAR = MEO.id("textures/gui/sprites/hud/nutrition_bar.png");
    public NutritionWidget(int width, int height) {
        super(0, 0, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (player == null) return;
        int barX = width / 2 + 20;
        int barY = height / 2;
        int barWidth = 38;
        int barHeight = 5;
        for (int i = 0; i < 3; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, NUTRITION_BAR,
                    barX, barY + i * 6,
                    0, 0,
                    barWidth, barHeight,
                    barWidth, barHeight);
            Identifier icon = switch (i){
                case 1 -> MEO.id("textures/gui/sprites/hud/carbohydrate_icon.png");
                case 2 -> MEO.id("textures/gui/sprites/hud/fat_icon.png");
                default -> MEO.id("textures/gui/sprites/hud/protein_icon.png");
            };

            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, icon,
                    barX + 48, barY + i * 6,
                    0, 0,
                    5, 5,
                    5, 5
            );
            long color = switch (i){
                case 1 -> 0xFF2E7227L;
                case 2 -> 0xFFD4B034L;
                default -> 0xFF83281BL;
            };
            float nutritionAmount = switch (i){
                case 1 -> player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1f);
                case 2 -> player.getAttachedOrElse(MEOAttachments.FAT, 1f);
                default -> player.getAttachedOrElse(MEOAttachments.PROTEIN, 1f);
            };
            int fillAmount = Math.round(36 * nutritionAmount + 1);
            graphics.fill(
                    barX + 1, barY + (6 * i) + 1,
                    barX + fillAmount, barY + (6 * i) + 4,
                    (int) color
            );
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}

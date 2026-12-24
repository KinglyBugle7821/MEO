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

public class NutritionWheelWidget extends AbstractWidget {
    public static final int TEXTURE_DIMENSION = 24;
    private static final Identifier NUTRITION_WHEEL_PROTEIN = Identifier.fromNamespaceAndPath(MEO.MOD_ID,"textures/gui/sprites/hud/nutrition_wheel_protein.png");
    private static final Identifier NUTRITION_WHEEL_CARBOHYDRATE = Identifier.fromNamespaceAndPath(MEO.MOD_ID,"textures/gui/sprites/hud/nutrition_wheel_carbohydrate.png");
    private static final Identifier NUTRITION_WHEEL_FAT = Identifier.fromNamespaceAndPath(MEO.MOD_ID,"textures/gui/sprites/hud/nutrition_wheel_fat.png");

    public NutritionWheelWidget(int x, int y) {
        super(x, y, TEXTURE_DIMENSION, TEXTURE_DIMENSION, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (player == null) return;

        float proteins = player.getAttachedOrElse(MEOAttachments.PROTEIN, 1f);
        float carbohydrates = player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1f);
        float fats = player.getAttachedOrElse(MEOAttachments.FAT, 1f);
        int offsetX = 13;
        int offsetY = 6;

        drawNutritionFill(graphics, NUTRITION_WHEEL_CARBOHYDRATE, carbohydrates, getX() + offsetX, getY() + offsetY);
        drawNutritionFill(graphics, NUTRITION_WHEEL_FAT, fats, getX() + offsetX, getY() + offsetY);
        drawNutritionFill(graphics, NUTRITION_WHEEL_PROTEIN, proteins, getX() + offsetX, getY() + offsetY);
    }

    private void drawNutritionFill(GuiGraphicsExtractor graphics, Identifier texture, float nutrition, int x, int y) {
        float fill = Math.max(0.0F, Math.min(1.0F, nutrition));
        float radius = fill * 10.0F;
        float radiusSquared = radius * radius;
        float center = (TEXTURE_DIMENSION - 1) / 2.0F;

        for (int textureY = 0; textureY < TEXTURE_DIMENSION; textureY++) {
            for (int textureX = 0; textureX < TEXTURE_DIMENSION; textureX++) {
                float dx = textureX - center;
                float dy = textureY - center;
                if (dx * dx + dy * dy <= radiusSquared) {
                    graphics.blit(RenderPipelines.GUI_TEXTURED, texture,
                            x + textureX, y + textureY, textureX, textureY, 1, 1,
                            TEXTURE_DIMENSION, TEXTURE_DIMENSION);
                }
            }
        }
    }
    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        return;
    }
}

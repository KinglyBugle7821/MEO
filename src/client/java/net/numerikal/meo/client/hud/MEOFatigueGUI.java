package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOFatigueGUI {
    private static final Identifier FATIGUE_BAR = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/thermometer_and_fatigue.png");

    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();

            Player player = client.player;

            if (player == null) return;
            float fatigue = player.getAttachedOrElse(MEOAttachments.FATIGUE, 1F);

            if (!MEOStaminaGUI.visible) return;

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            int fatigueWidth = 80, fatigueHeight = 2;
            int fatigueX = width / 2 - fatigueWidth / 2;
            int fatigueY = height - 40 - fatigueHeight;

            int fatigueVariableWidth = fatigueWidth / 2 - Math.round(-(fatigueWidth / 2) * fatigue + (fatigueWidth / 2));
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    FATIGUE_BAR,
                    fatigueX + (fatigueWidth - fatigueVariableWidth) - fatigueWidth / 2, fatigueY,
                    1, 48,
                    fatigueVariableWidth, fatigueHeight - 1,
                    139, 49
            );
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    FATIGUE_BAR,
                    fatigueX + fatigueWidth / 2, fatigueY,
                    42, 48,
                    fatigueVariableWidth, fatigueHeight - 1,
                    139, 49
            );
        };
    }
}

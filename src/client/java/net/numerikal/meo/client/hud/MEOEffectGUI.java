package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.system.player.temperature.MEOTempMech;

public class MEOEffectGUI {
    private static final Identifier FREEZING_GUI = Identifier.fromNamespaceAndPath(MEO.MOD_ID,"textures/misc/freezing_outline.png");
    private static final Identifier OVERHEAT_GUI = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/misc/overheat_outline.png");
    private static final Identifier NORMAL_GUI = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/misc/neutral.png");
    public static HudElement hudLayer(){
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            Player player = client.player;
            if (player == null) return;

            float playerTemperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37f);
            float coldIntensity = Math.clamp(
                    (MEOTempMech.FREEZING_THRESHOLD - playerTemperature + 1.0f), 0.0f, 1.0f
            );
            float heatIntensity = Math.clamp(
                    (playerTemperature - MEOTempMech.OVERHEATING_THRESHOLD + 1.0f), 0.0f, 1.0f
            );
            float intensity = Math.max(coldIntensity, heatIntensity);

            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    coldIntensity > 0 ? FREEZING_GUI : heatIntensity > 0 ? OVERHEAT_GUI : NORMAL_GUI,
                    0, 0,
                    0, 0,
                    width, height,
                    width, height,
                    ARGB.white(intensity)
                    );

        };
    }
}

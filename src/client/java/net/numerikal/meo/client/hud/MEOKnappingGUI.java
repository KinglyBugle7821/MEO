package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.animation.PlayerAnimationManager;
import net.numerikal.meo.network.payload.KnappingDataPayload;
import org.jspecify.annotations.Nullable;

public class MEOKnappingGUI {
    public static boolean visible = false;
    public static float totalTickProgress = 0;

    private static final Identifier KNAPPING_BAR = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/knapping_bar.png");

    public static void open() {
        visible = true;
        totalTickProgress = 0;
    }

    public static void close(@Nullable AbstractClientPlayer player) {
        if (visible) {
            visible = false;
            totalTickProgress = 0;
            if (player != null) {
                PlayerAnimationManager.playAnimation(player, MEOPlayerAnimations.KNAPPING_STAND);
            }
        }
    }

    public static void reset() {
        visible = false;
        totalTickProgress = 0;
    }

    public static void syncFromServer(boolean active, @Nullable AbstractClientPlayer player) {
        if (!active) {
            close(player);
        }
    }

    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();
            Player player = client.player;
            if (player == null || !visible) return;
            totalTickProgress += deltaTracker.getGameTimeDeltaPartialTick(true);

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            int barWidth = 16;
            int barHeight = 64;

            int barX = width / 2 + 150 - barWidth;
            int barY = height / 2 - barHeight;

            int targetYPosition = barY + 32;
            int targetXPosition = barX + 1;
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    KNAPPING_BAR,
                    barX, barY,
                    0, 0,
                    barWidth, barHeight,
                    barWidth, barHeight);
            graphics.fillGradient(targetXPosition, barY + 1, barX + barWidth - 1, targetYPosition, 0xFFFF0000, 0xFF00FF00);
            graphics.fillGradient(targetXPosition, targetYPosition, barX + barWidth - 1, barY + barHeight - 1, 0xFF00FF00, 0xFFFF0000);

            int lineStrikeYPosition = Math.toIntExact(Math.round(31 * Math.cos((Math.PI * totalTickProgress) / 60) + 32));
            graphics.horizontalLine(barX + 1, barX + barWidth - 2, barY + lineStrikeYPosition, 0xFF000000);

        };
    }
    public static void processStrike(Player player) {
        if (!visible) return;

        int lineStrikeYPosition = Math.toIntExact(
                Math.round(31 * Math.cos((Math.PI * totalTickProgress) / 60) + 32)
        );

        KnappingDataPayload payload = new KnappingDataPayload(
                true,
                lineStrikeYPosition
        );

        ClientPlayNetworking.send(payload);
    }
}

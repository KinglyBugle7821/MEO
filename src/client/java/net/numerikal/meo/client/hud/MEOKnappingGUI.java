package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.MEO;
import net.numerikal.meo.network.payload.KnappingDataPayload;
import net.numerikal.meo.registry.misc.MEOParticles;

public class MEOKnappingGUI {
    public static boolean visible = false;
    public static float totalTickProgress = 0;

    private static final Identifier KNAPPING_BAR = Identifier.fromNamespaceAndPath(MEO.MOD_ID, "textures/gui/sprites/hud/knapping_bar.png");

    public static void open() {
        visible = true;
        totalTickProgress = 0;
    }

    public static void close() {
        if (visible) {
            visible = false;
            totalTickProgress = 0;
        }
    }

    public static void reset() {
        visible = false;
        totalTickProgress = 0;
    }

    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();
            Player player = client.player;
            if (player == null || !visible) return;
            totalTickProgress += deltaTracker.getGameTimeDeltaPartialTick(true);

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            int barWidth = 64;
            int barHeight = 16;

            int barX = width / 2 - (barWidth / 2);
            int barY = height / 2 - (barHeight / 2) + 80;

            int targetXPosition = barX + 32;
            int targetYPosition = barY + 1;

            graphics.blit(
                    RenderPipelines.GUI_TEXTURED,
                    KNAPPING_BAR,
                    barX, barY,
                    0, 0,
                    barWidth, barHeight,
                    barWidth, barHeight);
            int lineStrikeXPosition = Math.toIntExact(Math.round(31 * Math.cos((Math.PI * totalTickProgress) / 60) + 32));
            graphics.verticalLine(barX + lineStrikeXPosition, barY + 1, barY + barHeight - 2, 0xFF000000);

        };
    }
    public static void processStrike(Player player) {
        if (!visible) return;

        int lineStrikeXPosition = Math.toIntExact(
                Math.round(31 * Math.cos((Math.PI * totalTickProgress) / 60) + 32)
        );
        Level level = player.level();

        var look = player.getHeadLookAngle();
        double yaw = Math.toRadians(player.getYRot());
        var right = new Vec3(Math.cos(yaw), 0.0, Math.sin(yaw));
        var down = right.cross(look).normalize();

        var spawn = player.position()
                .add(0.0, player.getEyeHeight(), 0.0)
                .add(look.scale(0.65))
                .add(down.scale(0.3));

        level.addParticle(MEOParticles.KNAPPING_SPARK,
                spawn.x, spawn.y, spawn.z,
                0.0, 0.0, 0.0);

        KnappingDataPayload payload = new KnappingDataPayload(
                true,
                lineStrikeXPosition
        );

        ClientPlayNetworking.send(payload);
    }
}

package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOInjuryGUI {
    public static final Identifier INJURY = MEO.id("textures/gui/sprites/hud/injury.png");
    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();
            Player player = client.player;

            float headInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0f);
            float bodyInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0f);
            float armsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f);
            float legsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0f);

            int width = client.getWindow().getGuiScaledWidth();
            int height = client.getWindow().getGuiScaledHeight();

            int textureWidth = 166, textureHeight = 72;

            int headInjuryOpacity = Math.round(Math.clamp(255 * headInjury, 0, 255));
            int bodyInjuryOpacity = Math.round(Math.clamp(255 * bodyInjury, 0, 255));
            int armsInjuryOpacity = Math.round(Math.clamp(255 * armsInjury, 0, 255));
            int legsInjuryOpacity = Math.round(Math.clamp(255 * legsInjury, 0, 255));

            //Body base
            int baseBodyTextureX = 4, baseBodyTextureY = 1;
            int baseBodyTextureWidth = 37, baseBodyTextureHeight = 70;

            int baseBodyX = width / 2 - baseBodyTextureWidth / 2, baseBodyY = height / 2 - baseBodyTextureHeight / 2;
            int baseBodyWidth = baseBodyTextureWidth, baseBodyHeight = baseBodyTextureHeight;

            //RenderPipeline renderPipeline, Identifier texture, int x, int y, float u, float v, int width, int height, int srcWidth, int srcHeight, int textureWidth, int textureHeight
            graphics.blit(RenderPipelines.GUI_TEXTURED, INJURY, baseBodyX, baseBodyY, baseBodyTextureX, baseBodyTextureY, baseBodyWidth, baseBodyHeight, baseBodyTextureWidth, baseBodyTextureHeight, textureWidth, textureHeight);
            //HEAD
        };
    }
}

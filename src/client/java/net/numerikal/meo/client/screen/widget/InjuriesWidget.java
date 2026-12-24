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

public class InjuriesWidget extends AbstractWidget {
    public static final Identifier INJURIES = MEO.id("textures/gui/sprites/hud/injury.png");



    public InjuriesWidget(int x, int y, int width, int height) {
        super(x, y, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (player == null) return;

        float headInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0f);
        float bodyInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0f);
        float armsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f);
        float legsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0f);

        boolean healthyHead = headInjury <= 0.3f, healthyBody = bodyInjury <= 0.3f, healthyArms = armsInjury <= 0.3f, healthyLegs = legsInjury <= 0.3f;
        boolean injuredHead = headInjury > 0.3f && headInjury <= 0.6f, injuredBody = bodyInjury > 0.3f && bodyInjury <= 0.6f, injuredArms = armsInjury > 0.3f && armsInjury <= 0.6f, injuredLegs = legsInjury > 0.3f && legsInjury <= 0.6f;
        boolean severeHead = headInjury > 0.6f && headInjury <= 1f, severeBody = bodyInjury > 0.6f && bodyInjury <= 1f, severeArms = armsInjury > 0.6f && armsInjury <= 1f, severeLegs = legsInjury > 0.6f && legsInjury <= 1f;

        int textureWidth = 166, textureHeight = 72;

        //Body
        int baseBodyTextureX = 4, baseBodyTextureY = 1;
        int baseBodyTextureWidth = 37, baseBodyTextureHeight = 70;

        int baseBodyWidth = baseBodyTextureWidth * 2, baseBodyHeight = baseBodyTextureHeight * 2;
        int baseBodyX = width / 2 - baseBodyWidth / 2, baseBodyY = height / 2 - baseBodyHeight / 2;

        //RenderPipeline renderPipeline, Identifier texture, int x, int y, float u, float v, int width, int height, int srcWidth, int srcHeight, int textureWidth, int textureHeight
        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                baseBodyX, baseBodyY,
                baseBodyTextureX, baseBodyTextureY,
                baseBodyWidth, baseBodyHeight,
                baseBodyTextureWidth, baseBodyTextureHeight,
                textureWidth, textureHeight);

        //Head
        int headTextureWidth = 11, headTextureHeight = 10;
        int headWidth = headTextureWidth * 2, headHeight = headTextureHeight * 2;
        int headX = baseBodyX + 26, headY = baseBodyY + 6;

        //Severe
        int severeHeadTextureX = 141, severeHeadTextureY = 4;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                headX, headY,
                severeHeadTextureX, severeHeadTextureY,
                headWidth, headHeight,
                headTextureWidth, headTextureHeight,
                textureWidth, textureHeight
        );
        //Injured
        int injuredHeadTextureX = 101, injuredHeadTextureY = 4;
        int injuredHeadAlpha = (int) (-850 * Math.clamp(headInjury, 0.3f, 0.6f)) + 510;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                headX, headY,
                injuredHeadTextureX, injuredHeadTextureY,
                headWidth, headHeight,
                headTextureWidth, headTextureHeight,
                textureWidth, textureHeight,
                (injuredHeadAlpha << 24) | 0xFFFFFF
        );
        //Healthy
        int healthyHeadTextureX = 60, healthyHeadTextureY = 4;
        int healthyHeadAlpha = (int) (-850 * Math.clamp(headInjury, 0f, 0.3f)) + 255;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                headX, headY,
                healthyHeadTextureX, healthyHeadTextureY,
                headWidth, headHeight,
                headTextureWidth, headTextureHeight,
                textureWidth, textureHeight,
                (healthyHeadAlpha << 24) | 0xFFFFFF
        );

        //Body
        int bodyTextureWidth = 11, bodyTextureHeight = 21;
        int bodyWidth = bodyTextureWidth * 2, bodyHeight = bodyTextureHeight * 2;
        int bodyX = baseBodyX + 26, bodyY = baseBodyY + 40;

        //Severe
        int severeBodyTextureX = 141, severeBodyTextureY = 21;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                bodyX, bodyY,
                severeBodyTextureX, severeBodyTextureY,
                bodyWidth, bodyHeight,
                bodyTextureWidth, bodyTextureHeight,
                textureWidth, textureHeight
        );
        //Injured
        int injuredBodyTextureX = 101, injuredBodyTextureY = 21;
        int injuredBodyAlpha = (int) (-850 * Math.clamp(bodyInjury, 0.3f, 0.6f)) + 510;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                bodyX, bodyY,
                injuredBodyTextureX, injuredBodyTextureY,
                bodyWidth, bodyHeight,
                bodyTextureWidth, bodyTextureHeight,
                textureWidth, textureHeight,
                (injuredBodyAlpha << 24) | 0xFFFFFF
        );
        //Healthy
        int healthyBodyTextureX = 60, healthyBodyTextureY = 21;
        int healthyBodyAlpha = (int) (-850 * Math.clamp(bodyInjury, 0f, 0.3f)) + 255;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED, INJURIES,
                bodyX, bodyY,
                healthyBodyTextureX, healthyBodyTextureY,
                bodyWidth, bodyHeight,
                bodyTextureWidth, bodyTextureHeight,
                textureWidth, textureHeight,
                (healthyBodyAlpha << 24) | 0xFFFFFF
        );


        //Arms
        int armsTextureWidth = 5, armsTextureHeight = 21;
        int armsWidth = armsTextureWidth * 2, armsHeight = armsTextureHeight * 2;
        int[] armsX = {baseBodyX + 60, baseBodyX + 4}, armsY = {baseBodyY + 40, baseBodyY + 40};

        //Severe
        int[] severeArmsTextureX = {130, 158}, severeArmsTextureY = {21, 21};

        for (int i = 0; i < 2; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, INJURIES,
                    armsX[i], armsY[i],
                    severeArmsTextureX[i], severeArmsTextureY[i],
                    armsWidth, armsHeight,
                    armsTextureWidth, armsTextureHeight,
                    textureWidth, textureHeight
            );
        }

        //Injured
        int[] injuredArmsTextureX = {90, 118}, injuredArmsTextureY = {21, 21};
        int injuredArmsAlpha = (int) (-850 * Math.clamp(armsInjury, 0.3f, 0.6f)) + 510;
        for (int i = 0; i < 2; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, INJURIES,
                    armsX[i], armsY[i],
                    injuredArmsTextureX[i], injuredArmsTextureY[i],
                    armsWidth, armsHeight,
                    armsTextureWidth, armsTextureHeight,
                    textureWidth, textureHeight,
                    (injuredArmsAlpha << 24) | 0xFFFFFF
            );
        }

        //Healthy
        int[] healthyArmsTextureX = {49, 77}, healthyArmsTextureY = {21, 21};
        int healthyArmsAlpha = (int) (-850 * Math.clamp(armsInjury, 0f, 0.3f)) + 255;

        for (int i = 0; i < 2; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, INJURIES,
                    armsX[i], armsY[i],
                    healthyArmsTextureX[i], healthyArmsTextureY[i],
                    armsWidth, armsHeight,
                    armsTextureWidth, armsTextureHeight,
                    textureWidth, textureHeight,
                    (healthyArmsAlpha << 24) | 0xFFFFFF
            );
        }

        //Legs
        int legsTextureWidth = 4, legsTextureHeight = 20;
        int legsWidth = legsTextureWidth * 2, legsHeight = legsTextureHeight * 2;
        int[] legsX = {baseBodyX + 24, baseBodyX + 42}, legsY = {baseBodyY + 94, baseBodyY + 94};

        //Severe
        int[] severeLegsTextureX = {140, 149}, severeLegsTextureY = {48, 48};

        for (int i = 0; i < 2; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, INJURIES,
                    legsX[i], legsY[i],
                    severeLegsTextureX[i], severeLegsTextureY[i],
                    legsWidth, legsHeight,
                    legsTextureWidth, legsTextureHeight,
                    textureWidth, textureHeight
            );
        }

        //Injured
        int[] injuredLegsTextureX = {100, 109}, injuredLegsTextureY = {48, 48};
        int injuredLegsAlpha = (int) (-850 * Math.clamp(legsInjury, 0.3f, 0.6f)) + 510;
        for (int i = 0; i < 2; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, INJURIES,
                    legsX[i], legsY[i],
                    injuredLegsTextureX[i], injuredLegsTextureY[i],
                    legsWidth, legsHeight,
                    legsTextureWidth, legsTextureHeight,
                    textureWidth, textureHeight,
                    (injuredLegsAlpha << 24) | 0xFFFFFF
            );
        }

        //Healthy
        int[] healthyLegsTextureX = {59, 68}, healthyLegsTextureY = {48, 48};
        int healthyLegsAlpha = (int) (-850 * Math.clamp(legsInjury, 0f, 0.3f)) + 255;

        for (int i = 0; i < 2; i++) {
            graphics.blit(
                    RenderPipelines.GUI_TEXTURED, INJURIES,
                    legsX[i], legsY[i],
                    healthyLegsTextureX[i], healthyLegsTextureY[i],
                    legsWidth, legsHeight,
                    legsTextureWidth, legsTextureHeight,
                    textureWidth, textureHeight,
                    (healthyLegsAlpha << 24) | 0xFFFFFF
            );
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}

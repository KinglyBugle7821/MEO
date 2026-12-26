package net.numerikal.meo.client.screen.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.client.util.MEOMisc;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class InjuryInfoWidget extends AbstractWidget {
    private enum BodyPart {
        HEAD,
        BODY,
        ARMS,
        LEGS
    }
    public InjuryInfoWidget(int width, int height) {
        super(0, 0, width, height, Component.empty());
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (player == null) return;

        graphics.centeredText(client.font, "Injury", width / 2 + 47, height / 2 + 25, 0xFFFFFFFF);
        int baseBodyTextureWidth = 37, baseBodyTextureHeight = 70;

        int baseBodyWidth = baseBodyTextureWidth * 2, baseBodyHeight = baseBodyTextureHeight * 2;
        int baseBodyX = width / 2 - baseBodyWidth / 2 - 32, baseBodyY = height / 2 - baseBodyHeight / 2;

        int headTextureWidth = 11, headTextureHeight = 10;
        int areaHeadWidth = headTextureWidth * 2, areaHeadHeight = headTextureHeight * 2;
        int areaHeadX = baseBodyX + 26, areaHeadY = baseBodyY + 6;

        int bodyTextureWidth = 11, bodyTextureHeight = 21;
        int areaBodyWidth = bodyTextureWidth * 2, areaBodyHeight = bodyTextureHeight * 2;
        int areaBodyX = baseBodyX + 26, areaBodyY = baseBodyY + 40;

        int armsTextureWidth = 5, armsTextureHeight = 21;
        int areaArmsWidth = armsTextureWidth * 2, areaArmsHeight = armsTextureHeight * 2;
        int[] areaArmsX = {baseBodyX + 60, baseBodyX + 4}, areaArmsY = {baseBodyY + 40, baseBodyY + 40};

        int legsTextureWidth = 4, legsTextureHeight = 20;
        int areaLegsWidth = legsTextureWidth * 2, areaLegsHeight = legsTextureHeight * 2;
        int[] areaLegsX = {baseBodyX + 24, baseBodyX + 42}, areaLegsY = {baseBodyY + 94, baseBodyY + 94};

        boolean isMouseOverHead = isMouseOver(areaHeadX, areaHeadY, areaHeadWidth, areaHeadHeight, mouseX, mouseY);
        boolean isMouseOverBody = isMouseOver(areaBodyX, areaBodyY, areaBodyWidth, areaBodyHeight, mouseX, mouseY);
        boolean isMouseOverArms =
                isMouseOver(areaArmsX[0], areaArmsY[0], areaArmsWidth, areaArmsHeight, mouseX, mouseY) ||
                isMouseOver(areaArmsX[1], areaArmsY[1], areaArmsWidth, areaArmsHeight, mouseX, mouseY);
        boolean isMouseOverLegs =
                isMouseOver(areaLegsX[0], areaLegsY[0], areaLegsWidth, areaLegsHeight, mouseX, mouseY) ||
                isMouseOver(areaLegsX[1], areaLegsY[1], areaLegsWidth, areaLegsHeight, mouseX, mouseY);

        if (!(isMouseOverHead || isMouseOverBody || isMouseOverArms || isMouseOverLegs)){
            float headInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0f);
            float bodyInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0f);
            float armsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f);
            float legsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0f);

            float averageInjury = MEOMisc.average(headInjury, bodyInjury, armsInjury, legsInjury);
            String bodyStatus = averageInjury <= 0.3f ?
                    "Healthy" : averageInjury > 0.3f && averageInjury <= 0.6f ?
                    "Injured" : averageInjury > 0.6f && averageInjury <= 1f ?
                    "Severe" : "Unknown";

            graphics.centeredText(client.font, Math.round(averageInjury * 100) + " %", width / 2 + 47, height / 2 + 40, MEOMisc.interpolateColor(0xFF00FF00, 0xFFFF0000, averageInjury));
            graphics.centeredText(client.font, bodyStatus, width / 2 + 47, height / 2 + 55, MEOMisc.interpolateColor(0xFF00FF00, 0xFFFF0000, averageInjury));
        }


        for (int i = 0; i < 4; i++){
            BodyPart bodyPart = switch (i){
                case 1 -> BodyPart.BODY;
                case 2 -> BodyPart.ARMS;
                case 3 -> BodyPart.LEGS;
                default -> BodyPart.HEAD;
            };
            boolean isMouseOverBodyPart = switch (bodyPart){
                case HEAD -> isMouseOverHead;
                case BODY -> isMouseOverBody;
                case ARMS -> isMouseOverArms;
                case LEGS -> isMouseOverLegs;
            };
            float injuryAmount = switch (bodyPart){
                case BodyPart.HEAD -> player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0f);
                case BodyPart.BODY -> player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0f);
                case BodyPart.ARMS -> player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f);
                case BodyPart.LEGS -> player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0f);
            };
            boolean isBandaged = switch (bodyPart){
                case HEAD -> player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_BANDAGED, false);
                case BODY -> player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_BANDAGED, false);
                case ARMS -> player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_BANDAGED, false);
                case LEGS -> player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_BANDAGED, false);
            };
            if (isMouseOverBodyPart) {
                String bodyPartStatus = isBandaged ?
                        "Bandaged" : injuryAmount <= 0.3f ?
                        "Healthy" : injuryAmount > 0.3f && injuryAmount <= 0.6f ?
                        "Injured" : injuryAmount > 0.6f && injuryAmount <= 1f ?
                        "Severe" : "Unknown";

                graphics.centeredText(client.font, Math.round(injuryAmount * 100) + " %", width / 2 + 47, height / 2 + 40, MEOMisc.interpolateColor(0xFF00FF00, 0xFFFF0000, injuryAmount));
                graphics.centeredText(client.font, bodyPartStatus, width / 2 + 47, height / 2 + 55, MEOMisc.interpolateColor(0xFF00FF00, 0xFFFF0000, injuryAmount));
            }
        }
    }

    private boolean isMouseOver(int x, int y, int width, int height, int mouseX, int mouseY){
        return (mouseX >= x && mouseX <= x + width) && (mouseY >= y && mouseY <= y + height) && (mouseX != Integer.MAX_VALUE || mouseY != Integer.MAX_VALUE);
    }
    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {

    }
}

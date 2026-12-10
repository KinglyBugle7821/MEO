package net.numerikal.meo.client.hud;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.client.network.ClientEnvironmentData;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class MEOAttributesGUI {
    public static boolean visible = false;

    public static HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();

            Player player = client.player;
            if (player == null || !visible) return;

            float playerTemperature = player.getAttachedOrElse(MEOAttachments.TEMPERATURE, 37F);
            float carbohydrates = player.getAttachedOrElse(MEOAttachments.CARBOHYDRATE, 1.0F);
            float proteins = player.getAttachedOrElse(MEOAttachments.PROTEIN, 1.0F);
            float fats = player.getAttachedOrElse(MEOAttachments.FAT, 1.0F);
            float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0F);
            float stamina = player.getAttachedOrElse(MEOAttachments.STAMINA, 1.0F);
            float headInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0F);
            float bodyInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0F);
            float armsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0F);
            float legsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0F);
            boolean headBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_BANDAGED, false);
            boolean bodyBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_BANDAGED, false);
            boolean armsBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_BANDAGED, false);
            boolean legsBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_BANDAGED, false);
            float fatigue = player.getAttachedOrElse(MEOAttachments.FATIGUE, 0F);
            float wetness = player.getAttachedOrElse(MEOAttachments.WETNESS, 0F);
            float exposure = player.getAttachedOrElse(MEOAttachments.EXPOSURE, 1F);
            float infectionTick = player.getAttachedOrElse(MEOAttachments.INFECTION_TICK, 6000);
            float feverTick = player.getAttachedOrElse(MEOAttachments.FEVER_TICK, 8400);

            int windDirection = ClientEnvironmentData.getWindDirection();
            float windStrength = ClientEnvironmentData.getWindStrength();
            String season = ClientEnvironmentData.getSeasonId() == 0 ? "Spring" :
                            ClientEnvironmentData.getSeasonId() == 1 ? "Summer" :
                            ClientEnvironmentData.getSeasonId() == 2 ? "Autumn" :
                            ClientEnvironmentData.getSeasonId() == 3 ? "Winter" : "Invalid Season";

            graphics.text(client.font, "PlayerTemperature: " + playerTemperature, 0, 0, 0xFFFFFFFF);
            graphics.text(client.font, "Carbohydrates: " + carbohydrates, 0, 10, 0xFFFFFFFF);
            graphics.text(client.font, "Proteins: " + proteins, 0, 20, 0xFFFFFFFF);
            graphics.text(client.font, "Fats: " + fats, 0, 30, 0xFFFFFFFF);
            graphics.text(client.font, "PlayerHydration: " + hydration, 0, 40, 0xFFFFFFFF);
            graphics.text(client.font, "PlayerStamina: " + stamina, 0, 50, 0xFFFFFFFF);
            graphics.text(client.font, "Head PlayerInjury: " + headInjury, 0, 60, 0xFFFFFFFF);
            graphics.text(client.font, "Body PlayerInjury: " + bodyInjury, 0, 70, 0xFFFFFFFF);
            graphics.text(client.font, "Arms PlayerInjury: " + armsInjury, 0, 80, 0xFFFFFFFF);
            graphics.text(client.font, "Legs PlayerInjury: " + legsInjury, 0, 90, 0xFFFFFFFF);
            graphics.text(client.font, "Is Head Bandaged: " + headBandaged, 0, 100, 0xFFFFFFFF);
            graphics.text(client.font, "Is Body Bandaged: " + bodyBandaged, 0, 110, 0xFFFFFFFF);
            graphics.text(client.font, "Are Arms Bandaged: " + armsBandaged, 0, 120, 0xFFFFFFFF);
            graphics.text(client.font, "Are Legs Bandaged: " + legsBandaged, 0, 130, 0xFFFFFFFF);
            graphics.text(client.font, "Player Fatigue: " + fatigue, 0, 140, 0xFFFFFFFF);
            graphics.text(client.font, "Player Wetness: " + wetness, 0, 150, 0xFFFFFFFF);
            graphics.text(client.font, "Player Exposure: " + exposure, 0, 160, 0xFFFFFFFF);
            graphics.text(client.font, "Infection Tick: " + infectionTick, 0, 170, 0xFFFFFFFF);
            graphics.text(client.font, "Fever Tick: " + feverTick, 0, 180, 0xFFFFFFFF);

            graphics.text(client.font, "Wind Direction: " + windDirection, 0, 190, 0xFFFFFFFF);
            graphics.text(client.font, "Wind Strength: " + windStrength, 0, 200, 0xFFFFFFFF);
            graphics.text(client.font, "Season: " + season, 0, 210, 0xFFFFFFFF);
        };
    }
}
package net.numerikal.meo.client.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.client.interaction.ClientKnappingInteraction;
import net.numerikal.meo.client.interaction.ClientPolishingInteraction;
import net.numerikal.meo.client.managers.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.managers.animation.PlayerAnimationManager;
import net.numerikal.meo.network.payload.*;
import net.numerikal.meo.client.renderer.CoughCameraShake;

public class ClientEasyNetworking {
    public ClientEasyNetworking(){
        ClientPlayNetworking.registerGlobalReceiver(
                CoughShakePayload.TYPE,
                (payload, context) -> context.client().execute(CoughCameraShake::start)
        );
        ClientPlayNetworking.registerGlobalReceiver(
                WindDataPayload.TYPE,
                (payload, context) -> context.client().execute(() ->
                        ClientEnvironmentData.updateWind(payload.direction(), payload.strength())
                )
        );
        ClientPlayNetworking.registerGlobalReceiver(
                SeasonDataPayload.TYPE,
                (payload, context) -> context.client().execute(() ->
                        ClientEnvironmentData.updateSeason(payload.seasonId())
                )
        );
        ClientPlayNetworking.registerGlobalReceiver(
                KnappingSyncPayload.TYPE,
                (payload, context) -> context.client().execute(() ->
                        ClientKnappingInteraction.syncFromServer(payload.active(), context.client())
                )
        );
        ClientPlayNetworking.registerGlobalReceiver(
                PolishingSyncPayload.TYPE,
                (payload, context) -> context.client().execute(() ->
                        ClientPolishingInteraction.syncFromServer(payload.active(), payload.progress(), context.client())
                )
        );
        ClientPlayNetworking.registerGlobalReceiver(
                PlayerAnimationPayload.TYPE,
                (payload, context) -> context.client().execute(() -> {
                    var level = context.client().level;
                    if (level == null) return;

                    var entity = level.getEntity(payload.entityId());
                    if (!(entity instanceof AbstractClientPlayer player)) return;

                    Identifier animation = switch (payload.animationKey()) {
                        case 0 -> MEOPlayerAnimations.KNAPPING_KNEEL;
                        case 1 -> MEOPlayerAnimations.KNAPPING;
                        case 2 -> MEOPlayerAnimations.KNAPPING_STAND;

                        case 3 -> MEOPlayerAnimations.POLISHING_START;
                        case 4 -> MEOPlayerAnimations.POLISHING;
                        case 5 -> MEOPlayerAnimations.POLISHING_STOP;

                        case 6 -> MEOPlayerAnimations.STUMP_HAND_START;
                        case 7 -> MEOPlayerAnimations.STUMP_HAND;
                        case 8 -> MEOPlayerAnimations.STUMP_HAND_STOP;

                        case 9 -> MEOPlayerAnimations.STUMP_SWORD_START;
                        case 10 -> MEOPlayerAnimations.STUMP_SWORD;
                        case 11 -> MEOPlayerAnimations.STUMP_SWORD_STOP;

                        case 12 -> MEOPlayerAnimations.STUMP_AXE_START;
                        case 13 -> MEOPlayerAnimations.STUMP_AXE;
                        case 14 -> MEOPlayerAnimations.STUMP_AXE_STOP;

                        case 15 -> MEOPlayerAnimations.BANDAGE_HEAD;
                        case 16 -> MEOPlayerAnimations.BANDAGE_BODY;
                        case 17 -> MEOPlayerAnimations.BANDAGE_ARMS;
                        case 18 -> MEOPlayerAnimations.BANDAGE_LEGS;

                        case 19 -> MEOPlayerAnimations.CLAY_TABLE_SHAPING;

                        case 20 -> MEOPlayerAnimations.BOWL_MIXING_START;
                        case 21 -> MEOPlayerAnimations.BOWL_MIXING;
                        case 22 -> MEOPlayerAnimations.BOWL_MIXING_END;

                        case 23 -> MEOPlayerAnimations.FRAME_LOOM_USE_START;
                        case 24 -> MEOPlayerAnimations.FRAME_LOOM_USE;
                        case 25 -> MEOPlayerAnimations.FRAME_LOOM_USE_STOP;
                        default -> null;
                    };

                    if (animation != null) {
                        PlayerAnimationManager.playAnimation(player, animation);
                    }
                })
        );
    }
}

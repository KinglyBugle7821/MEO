package net.numerikal.meo.network;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.entity.StumpBlockEntity;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.interaction.InteractionConditions;
import net.numerikal.meo.interaction.KnappingInteraction;
import net.numerikal.meo.interaction.PolishingInteraction;
import net.numerikal.meo.network.payload.*;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOComponents;

public class MEONetworking {

    public static void initialize() {

        PayloadTypeRegistry.clientboundPlay().register(
                WindDataPayload.TYPE,
                WindDataPayload.CODEC
        );
        PayloadTypeRegistry.clientboundPlay().register(
                SeasonDataPayload.TYPE,
                SeasonDataPayload.CODEC
        );
        PayloadTypeRegistry.clientboundPlay().register(
                KnappingSyncPayload.TYPE,
                KnappingSyncPayload.CODEC
        );
        PayloadTypeRegistry.serverboundPlay().register(
                KnappingDataPayload.TYPE,
                KnappingDataPayload.CODEC
        );
        PayloadTypeRegistry.clientboundPlay().register(
                PolishingSyncPayload.TYPE,
                PolishingSyncPayload.CODEC
        );
        PayloadTypeRegistry.clientboundPlay().register(
                PlayerAnimationPayload.TYPE,
                PlayerAnimationPayload.CODEC
        );
        PayloadTypeRegistry.clientboundPlay().register(
                CoughShakePayload.TYPE,
                CoughShakePayload.CODEC
        );
        PayloadTypeRegistry.serverboundPlay().register(
                PolishingDataPayload.TYPE,
                PolishingDataPayload.CODEC
        );
        PayloadTypeRegistry.serverboundPlay().register(
                RopeClimbingPayload.TYPE,
                RopeClimbingPayload.CODEC
        );
        PayloadTypeRegistry.serverboundPlay().register(
                FireStartingPayload.TYPE,
                FireStartingPayload.CODEC
        );
        PayloadTypeRegistry.serverboundPlay().register(
                PlaceBlockPayload.TYPE,
                PlaceBlockPayload.CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(
                KnappingDataPayload.TYPE,
                (payload, context) -> KnappingInteraction.forPlayer(context.player()).processServerStrike(context.player(), payload)
        );
        ServerPlayNetworking.registerGlobalReceiver(
                PolishingDataPayload.TYPE,
                (payload, context) -> PolishingInteraction.forPlayer(context.player()).processServerAction(context.player(), payload)
        );
        ServerPlayNetworking.registerGlobalReceiver(
                RopeClimbingPayload.TYPE,
                (payload, context) -> context.server().execute(() -> {
                    context.player().setNoGravity(payload.active());
                    if (payload.active()) context.player().setDeltaMovement(0.0, 0.0, 0.0);
                })
        );

        ServerPlayNetworking.registerGlobalReceiver(
                FireStartingPayload.TYPE,
                (payload, context) -> context.server().execute(() -> {
                    if (!payload.active()) return;
                    ServerPlayer player = context.player();
                    if (!player.isAlive() || !player.getMainHandItem().is(Items.STICK)
                            || !InteractionConditions.isLookingAtBlockTag(player.level(), player, 4.5, MEOTags.Blocks.STUMPS)) return;
                    var pos = InteractionConditions.getFrontBlockPos(player);
                    if (player.level().getBlockEntity(pos) instanceof StumpBlockEntity stump) {
                        var tinder = stump.getItem(4);
                        if (tinder.is(MEOItems.TINDER_BUNDLE)) {
                            tinder.set(MEOComponents.FIRE_TIME, 100);
                            tinder.set(MEOComponents.LIT, true);
                            stump.setChanged();
                        }
                    }
                })
        );

        ServerPlayNetworking.registerGlobalReceiver(
                PlaceBlockPayload.TYPE,
                (payload, context) -> context.server().execute(() -> {
                    ServerPlayer player = context.player();
                    boolean canPlace = player.isAlive()
                            && player.isWithinBlockInteractionRange(payload.pos(), 1.0)
                            && payload.state().getBlock().builtInRegistryHolder().key().identifier().getNamespace().equals(MEO.MOD_ID);
                    if (!canPlace) {
                        // Revert the client's prediction.
                        player.connection.send(new ClientboundBlockUpdatePacket(
                                payload.pos(),
                                player.level().getBlockState(payload.pos())
                        ));
                        return;
                    }
                    player.level().setBlock(payload.pos(), payload.state(), Block.UPDATE_ALL);
                })
        );

        ServerPlayConnectionEvents.JOIN.register(
                (handler, sender, server) -> syncPlayer(handler.player)
        );
        ServerPlayConnectionEvents.DISCONNECT.register(
                (handler, server) -> {
                    handler.player.setNoGravity(false);
                    KnappingInteraction.removePlayer(handler.player.getUUID());
                    PolishingInteraction.removePlayer(handler.player.getUUID());
                }
        );
        ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register(
                (player, origin, destination) -> {
                    KnappingInteraction.removePlayer(player.getUUID());
                    PolishingInteraction.removePlayer(player.getUUID());
                    ServerPlayNetworking.send(player, new KnappingSyncPayload(false, 0));
                    ServerPlayNetworking.send(player, new PolishingSyncPayload(false, 0));
                    syncPlayer(player);
                }
        );
        ServerPlayerEvents.AFTER_RESPAWN.register(
                (oldPlayer, newPlayer, alive) -> {
                    KnappingInteraction.removePlayer(newPlayer.getUUID());
                    PolishingInteraction.removePlayer(newPlayer.getUUID());
                    ServerPlayNetworking.send(newPlayer, new KnappingSyncPayload(false, 0));
                    ServerPlayNetworking.send(newPlayer, new PolishingSyncPayload(false, 0));
                    syncPlayer(newPlayer);
                }
        );
    }

    public static void syncPlayer(ServerPlayer player) {
        int direction = player.level().getAttachedOrElse(MEOAttachments.WIND_DIRECTION, 0);
        float strength = player.level().getAttachedOrElse(MEOAttachments.WIND_STRENGTH, 0.05F);
        int season = player.level().getAttachedOrElse(MEOAttachments.SEASON, 0);

        ServerPlayNetworking.send(player, new WindDataPayload(direction, strength));
        ServerPlayNetworking.send(player, new SeasonDataPayload(season));
    }

    public static void syncWind(ServerLevel level) {
        int direction = level.getAttachedOrElse(MEOAttachments.WIND_DIRECTION, 0);
        float strength = level.getAttachedOrElse(MEOAttachments.WIND_STRENGTH, 0.05F);
        WindDataPayload payload = new WindDataPayload(direction, strength);
        for (ServerPlayer player : level.players()) {
            ServerPlayNetworking.send(player, payload);
        }
    }

    public static void syncSeason(ServerLevel level) {
        int season = level.getAttachedOrElse(MEOAttachments.SEASON, 0);
        SeasonDataPayload payload = new SeasonDataPayload(season);
        for (ServerPlayer player : level.players()) {
            ServerPlayNetworking.send(player, payload);
        }
    }
}

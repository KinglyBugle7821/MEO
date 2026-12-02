package net.numerikal.meo.client.interaction;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.managers.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.managers.interaction.ClientInteraction;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import net.numerikal.meo.interaction.PolishingInteraction;
import net.numerikal.meo.network.payload.PolishingDataPayload;
import org.jspecify.annotations.Nullable;

public class ClientPolishingInteraction extends ClientInteraction {
    public static final Identifier ID = MEO.id("polishing");
    private static final long ACTION_COOLDOWN_MS = 500L;

    private static boolean polishing = false;

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public Identifier getStartAnimation() {
        return MEOPlayerAnimations.POLISHING_START;
    }

    @Override
    public @Nullable Identifier getActionAnimation() {
        return polishing ? null : MEOPlayerAnimations.POLISHING;
    }

    @Override
    public @Nullable Identifier getEndAnimation() {
        return MEOPlayerAnimations.POLISHING_STOP;
    }

    @Override
    public boolean canStart(Minecraft client, LocalPlayer player) {
        return client.level != null && PolishingInteraction.isFacingStump(client.level, player);
    }

    @Override
    public boolean isContinuous() {
        return true;
    }

    @Override
    public long getActionCooldownMs() {
        return ACTION_COOLDOWN_MS;
    }

    @Override
    public boolean locksMovement() {
        return true;
    }

    @Override
    public boolean locksCamera() {
        return true;
    }

    @Override
    public void onAction(Minecraft client, LocalPlayer player) {
        if (polishing) return;
        if (client.level == null || !(PolishingInteraction.isFacingStump(client.level, player) && PolishingInteraction.isHoldingFlake(player)) ) {
            ClientInteractionManager.stopIfActive(ID, client, true);
            return;
        }
        if (client.getConnection() != null) {
            polishing = true;
            ClientPlayNetworking.send(new PolishingDataPayload(true));
        }
    }

    @Override
    public void onEnd(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
        boolean wasPolishing = polishing;
        polishing = false;
        if (cancelled && wasPolishing && client.getConnection() != null) {
            ClientPlayNetworking.send(new PolishingDataPayload(false));
        }
    }

    @Override
    public void reset() {
        polishing = false;
    }

    public static void syncFromServer(boolean active, int progress, Minecraft client) {
        if (!active) {
            polishing = false;
            ClientInteractionManager.stopIfActive(ID, client, false);
        }
    }
}


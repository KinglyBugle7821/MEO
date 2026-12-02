package net.numerikal.meo.client.interaction;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.MEO;
import net.numerikal.meo.client.managers.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.hud.MEOKnappingGUI;
import net.numerikal.meo.client.managers.interaction.ClientInteraction;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import net.numerikal.meo.interaction.KnappingInteraction;
import net.numerikal.meo.network.payload.KnappingDataPayload;
import org.jspecify.annotations.Nullable;

public class ClientKnappingInteraction extends ClientInteraction {
    public static final Identifier ID = MEO.id("knapping");
    private static final long ACTION_COOLDOWN_MS = 500L;

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public Identifier getStartAnimation() {
        return MEOPlayerAnimations.KNAPPING_KNEEL;
    }

    @Override
    public @Nullable Identifier getActionAnimation() {
        return MEOPlayerAnimations.KNAPPING;
    }

    @Override
    public @Nullable Identifier getEndAnimation() {
        return MEOPlayerAnimations.KNAPPING_STAND;
    }

    @Override
    public boolean canStart(Minecraft client, LocalPlayer player) {
        return client.level != null && KnappingInteraction.isFacingStone(client.level, player);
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
    public boolean blocksAttackKey() {
        return true;
    }

    @Override
    public void onStart(Minecraft client, LocalPlayer player) {
        MEOKnappingGUI.open();
    }

    @Override
    public void onAction(Minecraft client, LocalPlayer player) {
        if (!MEOKnappingGUI.visible) return;
        MEOKnappingGUI.processStrike(player);
    }

    @Override
    public void onEnd(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
        MEOKnappingGUI.close();
        if (cancelled && client.getConnection() != null) {
            ClientPlayNetworking.send(new KnappingDataPayload(false, 0));
        }
    }

    @Override
    public void reset() {
        MEOKnappingGUI.reset();
    }

    public static void syncFromServer(boolean active, Minecraft client) {
        if (!active) {
            if (ClientInteractionManager.isActive(ID)) {
                ClientInteractionManager.stopIfActive(ID, client, false);
            } else {
                MEOKnappingGUI.close();
            }
        }
    }
}

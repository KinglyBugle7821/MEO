package net.numerikal.meo.client.interaction;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.entity.StumpBlockEntity;
import net.numerikal.meo.client.managers.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.managers.interaction.ClientInteraction;
import net.numerikal.meo.interaction.InteractionConditions;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.network.payload.FireStartingPayload;
import org.jspecify.annotations.Nullable;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import net.numerikal.meo.registry.items.MEOItems;

public class ClientFireStartingInteraction extends ClientInteraction {
    public static final Identifier ID = MEO.id("fire_starting");
    private static final int FIRE_STARTING_TICKS = 100;
    private boolean started;
    private int elapsedTicks;

    @Override public Identifier getId() { return ID; }
    @Override public Identifier getStartAnimation() { return MEOPlayerAnimations.FIRE_STARTING_START; }
    @Override public @Nullable Identifier getActionAnimation() { return MEOPlayerAnimations.FIRE_STARTING; }
    @Override public @Nullable Identifier getEndAnimation() { return MEOPlayerAnimations.FIRE_STARTING_STOP; }

    @Override
    public boolean canStart(Minecraft client, LocalPlayer player) {
        return client.level != null
                && InteractionConditions.isLookingAtBlockTag(client.level, player, 4.5, MEOTags.Blocks.STUMPS)
                && player.getMainHandItem().is(Items.STICK)
                && client.level.getBlockEntity(InteractionConditions.getFrontBlockPos(player)) instanceof StumpBlockEntity stump
                && stump.getItem(4).is(MEOItems.TINDER_BUNDLE);
    }

    @Override public boolean isContinuous() { return true; }
    @Override public boolean locksMovement() { return true; }
    @Override public boolean locksCamera() { return true; }

    @Override
    public void onStart(Minecraft client, LocalPlayer player) {
        started = false;
        elapsedTicks = 0;
    }

    @Override
    public void onAction(Minecraft client, LocalPlayer player) {
        if (started || !canStart(client, player)) return;
        started = true;
        elapsedTicks = 0;
    }

    @Override
    public void onTick(Minecraft client, LocalPlayer player) {
        if (!started) return;
        if (!canStart(client, player)) {
            ClientInteractionManager.stopIfActive(ID, client, true);
            return;
        }
        if (++elapsedTicks >= FIRE_STARTING_TICKS) {
            if (client.getConnection() != null) ClientPlayNetworking.send(new FireStartingPayload(true));
            ClientInteractionManager.stopIfActive(ID, client, false);
        }
    }

    @Override
    public void onEnd(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
        started = false;
        elapsedTicks = 0;
    }

    @Override
    public void reset() {
        started = false;
        elapsedTicks = 0;
    }
}

package net.numerikal.meo.client.interaction;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.RopeBlock;
import net.numerikal.meo.client.keybind.KeyHandler;
import net.numerikal.meo.client.managers.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.managers.animation.PlayerAnimationManager;
import net.numerikal.meo.client.managers.interaction.ClientInteraction;
import net.numerikal.meo.interaction.InteractionConditions;
import net.numerikal.meo.network.payload.RopeClimbingPayload;
import org.jspecify.annotations.Nullable;

public class ClientRopeClimbingInteraction extends ClientInteraction {
    public static final Identifier ID = MEO.id("rope_climbing");
    private static final double MOVEMENT_PER_TICK = 0.1;
    private static final int START_ANIMATION_TICKS = 20;
    private static final int TRANSITION_ANIMATION_TICKS = 5;
    private @Nullable Identifier currentMovementAnimation;
    private @Nullable Identifier pendingMovementAnimation;
    private int startAnimationTicks;
    private int transitionTicks;

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public Identifier getStartAnimation() {
        return MEOPlayerAnimations.ROPE_CLIMBING_START;
    }

    @Override
    public boolean canStart(Minecraft client, LocalPlayer player) {
        return client.level != null && (InteractionConditions.isFacingBlock(client.level, player, state -> state.getBlock() instanceof RopeBlock)
                || isOverlappingRope(client, player));
    }

    @Override
    public boolean isContinuous() {
        return true;
    }

    @Override
    public boolean locksMovement() {
        return true;
    }

    @Override
    public boolean stopAnimationOnEnd() {
        return true;
    }

    @Override
    public void onStart(Minecraft client, LocalPlayer player) {
        currentMovementAnimation = null;
        pendingMovementAnimation = null;
        startAnimationTicks = START_ANIMATION_TICKS;
        transitionTicks = 0;
        player.setNoGravity(true);
        player.setDeltaMovement(0.0, 0.0, 0.0);
        if (client.getConnection() != null) {
            ClientPlayNetworking.send(new RopeClimbingPayload(true));
        }
    }

    @Override
    public void onTick(Minecraft client, LocalPlayer player) {
        boolean climbing = KeyHandler.isUpHeldForInteraction();
        boolean descending = KeyHandler.isDownHeldForInteraction();

        player.setNoGravity(true);
        if (startAnimationTicks > 0) {
            startAnimationTicks--;
            player.setDeltaMovement(0.0, 0.0, 0.0);
            return;
        }

        Identifier movementAnimation = climbing == descending
                ? MEOPlayerAnimations.ROPE_STILL
                : climbing ? MEOPlayerAnimations.ROPE_CLIMBING : MEOPlayerAnimations.ROPE_DESCENDING;
        if (transitionTicks > 0) {
            transitionTicks--;
            if (transitionTicks == 0 && pendingMovementAnimation != null) {
                PlayerAnimationManager.playAnimation(player, pendingMovementAnimation);
                currentMovementAnimation = pendingMovementAnimation;
                pendingMovementAnimation = null;
            }
        } else if (movementAnimation.equals(MEOPlayerAnimations.ROPE_STILL)
                && !movementAnimation.equals(currentMovementAnimation)) {
            PlayerAnimationManager.playAnimation(player, movementAnimation);
            currentMovementAnimation = movementAnimation;
        } else if (!movementAnimation.equals(currentMovementAnimation)) {
            if (currentMovementAnimation == null || currentMovementAnimation.equals(MEOPlayerAnimations.ROPE_STILL)) {
                Identifier transition = climbing
                        ? MEOPlayerAnimations.ROPE_STILL_TO_CLIMBING
                        : MEOPlayerAnimations.ROPE_STILL_TO_DESCENDING;
                PlayerAnimationManager.playAnimation(player, transition);
                currentMovementAnimation = transition;
                pendingMovementAnimation = movementAnimation;
                transitionTicks = TRANSITION_ANIMATION_TICKS;
            } else {
                PlayerAnimationManager.playAnimation(player, movementAnimation);
                currentMovementAnimation = movementAnimation;
            }
        }
        if (climbing == descending) {
            player.setDeltaMovement(0.0, 0.0, 0.0);
            return;
        }
        player.setPos(player.getX(), player.getY() + (climbing ? MOVEMENT_PER_TICK : -MOVEMENT_PER_TICK), player.getZ());
        player.setDeltaMovement(0.0, 0.0, 0.0);
    }

    @Override
    public void onEnd(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
        currentMovementAnimation = null;
        pendingMovementAnimation = null;
        startAnimationTicks = 0;
        transitionTicks = 0;
        if (player != null) {
            player.setNoGravity(false);
            player.setDeltaMovement(0.0, 0.0, 0.0);
        }
        if (client.getConnection() != null) {
            ClientPlayNetworking.send(new RopeClimbingPayload(false));
        }
    }

    @Override
    public void reset() {
        currentMovementAnimation = null;
        pendingMovementAnimation = null;
        startAnimationTicks = 0;
        transitionTicks = 0;
    }

    private static boolean isOverlappingRope(Minecraft client, LocalPlayer player) {
        AABB bounds = player.getBoundingBox();
        BlockPos min = BlockPos.containing(bounds.minX, bounds.minY, bounds.minZ);
        BlockPos max = BlockPos.containing(bounds.maxX, bounds.maxY, bounds.maxZ);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            if (client.level.getBlockState(pos).getBlock() instanceof RopeBlock
                    && new AABB(pos).intersects(bounds)) {
                return true;
            }
        }
        return false;
    }
}

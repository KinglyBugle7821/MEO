package net.numerikal.meo.client.managers.interaction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.numerikal.meo.client.managers.animation.PlayerAnimationManager;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Coordinates situational player interactions triggered by the interact key (R) and action key (Left Click).
 */
public final class ClientInteractionManager {
    private static final List<ClientInteraction> INTERACTIONS = new ArrayList<>();
    private static final Map<Identifier, Long> LAST_START_TIMES = new ConcurrentHashMap<>();
    private static final Map<Identifier, Long> LAST_ACTION_TIMES = new ConcurrentHashMap<>();

    private static @Nullable ClientInteraction activeInteraction = null;
    private static int activeTicks = 0;

    private ClientInteractionManager() {}

    public static <T extends ClientInteraction> T register(T interaction) {
        for (ClientInteraction existing : INTERACTIONS) {
            if (existing.getId().equals(interaction.getId())) {
                throw new IllegalArgumentException("Duplicate interaction id: " + interaction.getId());
            }
        }
        INTERACTIONS.add(interaction);
        INTERACTIONS.sort(Comparator.comparingInt(ClientInteraction::getPriority).reversed());
        return interaction;
    }

    public static void handleInteractKey(Minecraft client, LocalPlayer player) {
        if (activeInteraction != null) {
            stopActiveInteraction(client, player, true);
            return;
        }

        if (client.level == null || !player.isAlive() || client.gui.screen() != null) {
            return;
        }

        ClientInteraction matched = findMatchingInteraction(client, player);
        if (matched == null) {
            player.sendOverlayMessage(Component.translatable("interaction.meo.none_available"));
            return;
        }

        long now = System.currentTimeMillis();
        long lastStart = LAST_START_TIMES.getOrDefault(matched.getId(), 0L);
        if (now - lastStart < matched.getStartCooldownMs()) {
            return;
        }
        LAST_START_TIMES.put(matched.getId(), now);

        PlayerAnimationManager.playAnimation(player, matched.getStartAnimation());
        matched.onStart(client, player);

        if (matched.isContinuous() || matched.getDurationTicks() > 0) {
            activeInteraction = matched;
            activeTicks = 0;
        }
    }

    public static void handleActionKey(Minecraft client, LocalPlayer player) {
        ClientInteraction current = activeInteraction;
        if (current == null) return;

        long now = System.currentTimeMillis();
        long lastAction = LAST_ACTION_TIMES.getOrDefault(current.getId(), 0L);
        if (now - lastAction < current.getActionCooldownMs()) {
            return;
        }
        LAST_ACTION_TIMES.put(current.getId(), now);

        Identifier actionAnim = current.getActionAnimation();
        if (actionAnim != null) {
            PlayerAnimationManager.playAnimation(player, actionAnim);
        }
        current.onAction(client, player);
    }

    public static void tick(Minecraft client, LocalPlayer player) {
        ClientInteraction current = activeInteraction;
        if (current == null) return;

        if (client.level == null
                || !player.isAlive()
                || client.gui.screen() != null
                || !current.canContinue(client, player)) {
            stopActiveInteraction(client, player, true);
            return;
        }

        current.onTick(client, player);
        if (activeInteraction != current) return;

        if (activeTicks == 14 && current.getLoopAnimation() != null) {
            PlayerAnimationManager.playAnimation(player, current.getLoopAnimation());
        }

        if (!current.isContinuous() && current.getDurationTicks() > 0) {
            activeTicks++;
            if (activeTicks >= current.getDurationTicks()) {
                stopActiveInteraction(client, player, false);
            }
        }
    }

    public static void stopActiveInteraction(Minecraft client, @Nullable LocalPlayer player, boolean cancelled) {
        ClientInteraction current = activeInteraction;
        if (current == null) return;

        activeInteraction = null;
        activeTicks = 0;

        if (player != null) {
            Identifier endAnim = current.getEndAnimation();
            if (endAnim != null) {
                PlayerAnimationManager.playAnimation(player, endAnim);
            } else if (current.stopAnimationOnEnd()) {
                PlayerAnimationManager.stopAnimation(player);
            }
        }

        current.onEnd(client, player, cancelled);
    }

    public static void stopIfActive(Identifier interactionId, Minecraft client, boolean cancelled) {
        if (isActive(interactionId)) {
            stopActiveInteraction(client, client.player, cancelled);
        }
    }

    public static boolean isActive(Identifier interactionId) {
        return activeInteraction != null && activeInteraction.getId().equals(interactionId);
    }

    public static boolean isAnyActive() {
        return activeInteraction != null;
    }

    public static boolean shouldLockMovement() {
        return activeInteraction != null && activeInteraction.locksMovement();
    }

    public static boolean shouldLockCamera() {
        return activeInteraction != null && activeInteraction.locksCamera();
    }

    public static boolean shouldBlockAttackKey() {
        return activeInteraction != null && activeInteraction.blocksAttackKey();
    }

    public static void reset() {
        activeInteraction = null;
        activeTicks = 0;
        LAST_START_TIMES.clear();
        LAST_ACTION_TIMES.clear();
        for (ClientInteraction interaction : INTERACTIONS) {
            interaction.reset();
        }
    }

    private static @Nullable ClientInteraction findMatchingInteraction(Minecraft client, LocalPlayer player) {
        for (ClientInteraction interaction : INTERACTIONS) {
            if (interaction.canStart(client, player)) {
                return interaction;
            }
        }
        return null;
    }
}

package net.numerikal.meo.client.interaction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.numerikal.meo.client.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.animation.PlayerAnimationManager;
import net.numerikal.meo.client.hud.MEOKnappingGUI;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ClientKnappingInteraction {
    private static final Map<UUID, Long> LAST_CLICK_TIMES = new ConcurrentHashMap<>();
    private static final long COOLDOWN = 500;

    public static void onClientKnapping(Minecraft client) {
        AbstractClientPlayer player = client.player;
        if (player == null) return;
        long now = System.currentTimeMillis();
        long lastClickTime = LAST_CLICK_TIMES.getOrDefault(player.getUUID(), 0L);
        if (!MEOKnappingGUI.visible || now - lastClickTime < COOLDOWN) return;
        LAST_CLICK_TIMES.put(player.getUUID(), now);
        PlayerAnimationManager.playAnimation(player, MEOPlayerAnimations.KNAPPING);
        MEOKnappingGUI.processStrike(player);
    }

    public static void reset() {
        LAST_CLICK_TIMES.clear();
    }
}

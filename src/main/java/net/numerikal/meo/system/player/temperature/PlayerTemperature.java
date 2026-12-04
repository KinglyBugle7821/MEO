package net.numerikal.meo.system.player.temperature;

import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.misc.MEOEffects;

public class PlayerTemperature {
    public static void serverTick(ServerPlayer player) {
        if (player.tickCount % 10 == 0) {
            MEOTempMech.tempMech(player);
        }
    }
}

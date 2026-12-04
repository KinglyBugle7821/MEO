package net.numerikal.meo.system.player;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOEffects;
import net.numerikal.meo.util.MEOCalculations;
import net.numerikal.meo.util.MEOEffectManager;
import net.numerikal.meo.util.MEOMiniHelper;

public class PlayerHydration {
    public static void serverTick(ServerPlayer player) {
        float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0F);

        if (player.tickCount % 20 == 0){
            float hydrationDecreaser = MEOCalculations.THCorrelation(player);
            hydration -= hydrationDecreaser;

            player.setAttached(MEOAttachments.HYDRATION, Math.clamp(hydration, 0f, 1f));

            if ((hydration <= 0.5f) && player.isInWater()){
                hydration = 0.5f;
                player.setAttached(MEOAttachments.HYDRATION, hydration);
            }
            if ((hydration <= 0.25f) && player.level().isRainingAt(player.blockPosition())){
                hydration = 0.25f;
                player.setAttached(MEOAttachments.HYDRATION, hydration);
            }

            if (hydration == 0) MEOMiniHelper.hurtServer(player, MEODamageTypes.DEHYDRATION_DAMAGE, 1f);
        }
        if (hydration <= 0.2f) MEOEffectManager.addEffect(player, MobEffects.NAUSEA, 20 * 5, 0);

        MEOAttachments.keepAttachmentInbound(player, MEOAttachments.HYDRATION, 1.0f, 0f, 1f);
    }
}

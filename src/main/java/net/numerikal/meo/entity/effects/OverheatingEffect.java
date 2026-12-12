package net.numerikal.meo.entity.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOMiniHelper;

public class OverheatingEffect extends MobEffect {
    public OverheatingEffect() {
        super(MobEffectCategory.HARMFUL, 0xff9100);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        if (entity.tickCount % 20 == 0) {
            float damage = amplifier >= 2 ? 2.0f : amplifier == 1 ? 1.0f : 0.5f;
            MEOMiniHelper.hurtServer(entity, MEODamageTypes.OVERHEATING_DAMAGE, damage);
            if (entity instanceof Player player) {
                float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0f);
                float hydrationLoss = amplifier >= 2 ? 0.006f : amplifier == 1 ? 0.004f : 0.0025f;
                player.setAttached(MEOAttachments.HYDRATION, Math.max(0.0f, hydration - hydrationLoss));
            }
        }

        return super.applyEffectTick(level, entity, amplifier);
    }
}

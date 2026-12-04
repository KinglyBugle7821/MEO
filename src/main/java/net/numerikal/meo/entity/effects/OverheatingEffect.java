package net.numerikal.meo.entity.effects;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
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
            MEOMiniHelper.hurtServer(entity, MEODamageTypes.OVERHEATING_DAMAGE, 1.0f * (amplifier + 1));
            if (entity instanceof Player player) {
                float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1.0f);
                player.setAttached(MEOAttachments.HYDRATION, hydration - 0.005f);
            }
        }

        return super.applyEffectTick(level, entity, amplifier);
    }
}

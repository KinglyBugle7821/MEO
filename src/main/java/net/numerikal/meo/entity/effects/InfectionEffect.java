package net.numerikal.meo.entity.effects;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.util.MEOMiniHelper;

public class InfectionEffect extends MobEffect {
    public InfectionEffect() {
        super(MobEffectCategory.HARMFUL, 0xFF0000);
    }
    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        if (entity.tickCount % (20 * 15) == 0)
            MEOMiniHelper.hurtServer(entity, MEODamageTypes.INFECTION_DAMAGE, 1.0f * (amplifier + 1));
        return super.applyEffectTick(level, entity, amplifier);
    }
}

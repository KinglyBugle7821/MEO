
package net.numerikal.meo.entity.effects;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.numerikal.meo.data.MEODamageTypes;

public class BleedingEffect extends MobEffect {

    public BleedingEffect() {
        super(MobEffectCategory.HARMFUL, 0xFF0000);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(
            ServerLevel level,
            LivingEntity entity,
            int amplifier
    ) {
        int interval = switch (amplifier) {
            case 0 -> 20 * 5;
            case 1 -> 20 * 3;
            default -> 20 * 2;
        };

        float damage = switch (amplifier) {
            case 0, 1 -> 1.0F;
            default -> 2.0F;
        };

        if (entity.tickCount % interval == 0) {
            DamageSource damageSource = new DamageSource(
                    level.registryAccess()
                            .lookupOrThrow(Registries.DAMAGE_TYPE)
                            .getOrThrow(MEODamageTypes.BLEEDING_DAMAGE)
            );

            entity.hurtServer(level, damageSource, damage);
        }

        return true;
    }
}

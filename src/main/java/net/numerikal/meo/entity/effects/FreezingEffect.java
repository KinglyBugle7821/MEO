package net.numerikal.meo.entity.effects;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.numerikal.meo.MEO;

public class FreezingEffect extends MobEffect {
    private static final Identifier FREEZING_ID =
            Identifier.fromNamespaceAndPath(MEO.MOD_ID, "freezing");

    public FreezingEffect() {
        super(MobEffectCategory.HARMFUL, 0x99ffff);
    }
    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        DamageSource damageSource = new DamageSource(
                level.registryAccess()
                        .lookupOrThrow(Registries.DAMAGE_TYPE)
                        .get(DamageTypes.FREEZE.identifier()).orElseThrow());
        if (entity.tickCount % 20 == 0) {
            entity.hurtServer(level, damageSource, 1.0f);
            applySlowness(entity, 0);
        }

        return super.applyEffectTick(level, entity, amplifier);
    }

    @Override
    public void onEffectRemoved(MobEffectInstance effectInstance, LivingEntity entity) {
        removeSlowness(entity);
        super.onEffectRemoved(effectInstance, entity);
    }

    public static void applySlowness(LivingEntity entity, int amplifier) {
        var attribute = entity.getAttribute(Attributes.MOVEMENT_SPEED);

        if (attribute == null) return;

        if (attribute.getModifier(FREEZING_ID) == null) {
            attribute.addTransientModifier(
                    new AttributeModifier(
                            FREEZING_ID,
                            -0.2 * (amplifier + 1),
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    )
            );
        }
    }
    public static void removeSlowness(LivingEntity entity) {
        var attribute = entity.getAttribute(Attributes.MOVEMENT_SPEED);

        if (attribute != null) {
            attribute.removeModifier(FREEZING_ID);
        }
    }
}

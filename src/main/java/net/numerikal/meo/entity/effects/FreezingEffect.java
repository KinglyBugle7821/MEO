package net.numerikal.meo.entity.effects;

import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.numerikal.meo.MEO;
import net.numerikal.meo.util.MEOMiniHelper;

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
        if (entity.tickCount % 20 == 0) {
            float damage = amplifier >= 2 ? 2.0f : amplifier == 1 ? 1.0f : 0.5f;
            MEOMiniHelper.hurtServer(entity, DamageTypes.FREEZE, damage);
            applySlowness(entity, amplifier);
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

        attribute.removeModifier(FREEZING_ID);
        double slowdown = Math.min(0.4, 0.1 * (amplifier + 1));
        attribute.addTransientModifier(new AttributeModifier(
                FREEZING_ID,
                -slowdown,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        ));
    }
    public static void removeSlowness(LivingEntity entity) {
        var attribute = entity.getAttribute(Attributes.MOVEMENT_SPEED);

        if (attribute != null) {
            attribute.removeModifier(FREEZING_ID);
        }
    }
}

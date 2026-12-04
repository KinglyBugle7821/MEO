package net.numerikal.meo.entity.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class DehydrationEffect extends MobEffect {
    public DehydrationEffect() {
        super(MobEffectCategory.HARMFUL, 0xFF005555);
    }
}

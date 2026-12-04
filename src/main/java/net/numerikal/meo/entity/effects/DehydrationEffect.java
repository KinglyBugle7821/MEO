package net.numerikal.meo.entity.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.registry.misc.MEOAttachments;

public class DehydrationEffect extends MobEffect {
    public DehydrationEffect() {
        super(MobEffectCategory.HARMFUL, 0xFF005555);
    }
    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        if (entity.tickCount % 20 == 0 && (entity instanceof Player player)){
               float hydration = player.getAttachedOrElse(MEOAttachments.HYDRATION, 1f);
               player.setAttached(MEOAttachments.HYDRATION, hydration - 0.015f);
        }
        return super.applyEffectTick(level, entity, amplifier);
    }
}

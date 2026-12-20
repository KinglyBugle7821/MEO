package net.numerikal.meo.entity.effects;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.numerikal.meo.MEO;
import net.numerikal.meo.network.payload.CoughShakePayload;
import net.numerikal.meo.registry.misc.MEOSounds;

public class CoughingEffect extends MobEffect {
    private static final Identifier COUGHING_ID =
            Identifier.fromNamespaceAndPath(MEO.MOD_ID, "coughing");

    public CoughingEffect() {
        super(MobEffectCategory.HARMFUL, 0xFFFFFF00);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return tickCount % 20 == 0;
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        int random = serverLevel.getRandom().nextInt(0, 15);
        if (random == 1){
            mob.addEffect(
                    new MobEffectInstance(
                            MobEffects.SLOWNESS,
                            20 * 3,
                            0,
                            false,
                            false,
                            false)
            );
            serverLevel.playSound(null, mob.blockPosition(), MEOSounds.PLAYER_COUGHING, SoundSource.PLAYERS);
            if (mob instanceof ServerPlayer player) {
                ServerPlayNetworking.send(player, new CoughShakePayload());
            }
        }

        return super.applyEffectTick(serverLevel, mob, amplification);
    }
}

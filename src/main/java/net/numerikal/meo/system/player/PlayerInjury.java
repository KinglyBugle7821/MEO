package net.numerikal.meo.system.player;

import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOEffects;
import net.numerikal.meo.util.MEOEffectManager;

public class PlayerInjury {
    public static void initialize() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register((livingEntity, damageSource, baseDamage, damageTaken, blocked) -> {
            if (livingEntity instanceof Player player){
                ResourceKey<DamageType> damageType = damageSource.typeHolder().unwrapKey().orElse(null);

                if (damageType == null) return;

                setInjury(DamageTypes.ARROW, 0.5f, 1, 1, 0.5f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.BAD_RESPAWN_POINT, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.CACTUS, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.CAMPFIRE, 0.1f, 1, 0.1f, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.ENDER_PEARL, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.EXPLOSION, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.FALL, 0, 0, 0, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.FALLING_ANVIL, 1, 1, 0.5f, 0.5f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.FALLING_STALACTITE, 1, 0.5f, 0.2f, 0f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.FIREBALL, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.FIREWORKS, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.FLY_INTO_WALL, 1, 1, 0.5f, 0.5f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.GENERIC, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.GENERIC_KILL, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.HOT_FLOOR, 0, 0, 0, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.IN_FIRE, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.IN_WALL, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.INDIRECT_MAGIC, 0.5f, 1, 1, 0.5f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.LAVA, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.LIGHTNING_BOLT, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.MACE_SMASH, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.MAGIC, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.MOB_ATTACK, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.MOB_ATTACK_NO_AGGRO, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.MOB_PROJECTILE, 1, 1, 1, 0.5f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.ON_FIRE, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.PLAYER_ATTACK, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.PLAYER_EXPLOSION, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.SPEAR, 0.5f, 1, 0.7f, 0.2f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.STALAGMITE, 0, 0.2f, 0.2f, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.SULFUR_CUBE_HOT, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.SWEET_BERRY_BUSH, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.THORNS, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.TRIDENT, 0.8f, 1, 0.5f, 0.5f, damageTaken, baseDamage, player, damageType);
                setInjury(DamageTypes.UNATTRIBUTED_FIREBALL, 1, 1, 1, 1, damageTaken, baseDamage, player, damageType);
            }
        });
    }

    public static void serverTick(ServerPlayer player) {
        int infectionTick = player.getAttachedOrElse(MEOAttachments.INFECTION_TICK, 6000);
        int feverTick = player.getAttachedOrElse(MEOAttachments.FEVER_TICK, 8400);

        float origHead = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0.0F);
        float origBody = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0.0F);
        float origArms = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0.0F);
        float origLegs = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0.0F);

        float headInjury = Math.clamp(origHead, 0.0F, 1.0F);
        float bodyInjury = Math.clamp(origBody, 0.0F, 1.0F);
        float armsInjury = Math.clamp(origArms, 0.0F, 1.0F);
        float legsInjury = Math.clamp(origLegs, 0.0F, 1.0F);

        if (player.isSleepingLongEnough()){
            headInjury = Math.max(0f, headInjury - 0.1f);
            bodyInjury = Math.max(0f, bodyInjury - 0.1f);
            armsInjury = Math.max(0f, armsInjury - 0.1f);
            legsInjury = Math.max(0f, legsInjury - 0.1f);
        }

        if (player.tickCount % 1200 == 0){
            if (headInjury > 0) headInjury = Math.max(0f, headInjury - 0.01f);
            if (bodyInjury > 0) bodyInjury = Math.max(0f, bodyInjury - 0.01f);
            if (armsInjury > 0) armsInjury = Math.max(0f, armsInjury - 0.01f);
            if (legsInjury > 0) legsInjury = Math.max(0f, legsInjury - 0.01f);
        }

        headInjury = Math.round(100 * headInjury) / 100f;
        bodyInjury = Math.round(100 * bodyInjury) / 100f;
        armsInjury = Math.round(100 * armsInjury) / 100f;
        legsInjury = Math.round(100 * legsInjury) / 100f;

        if (Float.compare(headInjury, origHead) != 0) player.setAttached(MEOAttachments.PLAYER_HEAD_INJURY, headInjury);
        if (Float.compare(bodyInjury, origBody) != 0) player.setAttached(MEOAttachments.PLAYER_BODY_INJURY, bodyInjury);
        if (Float.compare(armsInjury, origArms) != 0) player.setAttached(MEOAttachments.PLAYER_ARMS_INJURY, armsInjury);
        if (Float.compare(legsInjury, origLegs) != 0) player.setAttached(MEOAttachments.PLAYER_LEGS_INJURY, legsInjury);

        if (headInjury >= 0.2f || bodyInjury >= 0.2f || armsInjury >= 0.2f || legsInjury >= 0.2f){
            int nextInfection = infectionTick - 1;
            int nextFever = feverTick - 1;
            if (nextInfection <= 0) {
                player.addEffect(new MobEffectInstance(MEOEffects.INFECTION, 20 * 60 * 5, 0, false, false, false));
                nextInfection = 6000;
            }
            if (nextFever <= 0){
                player.addEffect(new MobEffectInstance(MEOEffects.FEVER, 20 * 60 * 7, 0, false, false, false));
                nextFever = 8400;
            }
            if (nextInfection != infectionTick) player.setAttached(MEOAttachments.INFECTION_TICK, nextInfection);
            if (nextFever != feverTick) player.setAttached(MEOAttachments.FEVER_TICK, nextFever);
        } else {
            if (infectionTick != 6000) player.setAttached(MEOAttachments.INFECTION_TICK, 6000);
            if (feverTick != 8400) player.setAttached(MEOAttachments.FEVER_TICK, 8400);
        }

        if (headInjury >= 0.9f) {
            MEOEffectManager.InjuryEffect.head(player, 3);
        } else if (headInjury >= 0.5f) {
            MEOEffectManager.InjuryEffect.head(player, 2);
        } else if (headInjury >= 0.3f) {
            MEOEffectManager.InjuryEffect.head(player, 1);
        }

        if (bodyInjury >= 0.9f) {
            MEOEffectManager.InjuryEffect.body(player, 3);
        } else if (bodyInjury >= 0.5f) {
            MEOEffectManager.InjuryEffect.body(player, 2);
        } else if (bodyInjury >= 0.3f) {
            MEOEffectManager.InjuryEffect.body(player, 1);
        }

        if (armsInjury >= 0.9f) {
            MEOEffectManager.InjuryEffect.arms(player, 3);
        } else if (armsInjury >= 0.5f) {
            MEOEffectManager.InjuryEffect.arms(player, 2);
        } else if (armsInjury >= 0.3f) {
            MEOEffectManager.InjuryEffect.arms(player, 1);
        }

        if (legsInjury >= 0.9f) {
            MEOEffectManager.InjuryEffect.legs(player, 3);
        } else if (legsInjury >= 0.5f) {
            MEOEffectManager.InjuryEffect.legs(player, 2);
        } else if (legsInjury >= 0.3f) {
            MEOEffectManager.InjuryEffect.legs(player, 1);
        }
    }

    private static void setInjury(ResourceKey<DamageType> damageType,
                           float headModifier, float bodyModifier,
                           float armsModifier, float legsModifier,
                           float damageTaken, float baseDamage,
                           Player player, ResourceKey<DamageType> playerDamageType){
        if (!playerDamageType.equals(damageType)) return;

        float injuryMultiplier = damageTaken / 20F;
        player.setAttached(MEOAttachments.PLAYER_HEAD_INJURY,
                Math.clamp(player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0F)
                        + injuryMultiplier * headModifier / 5F, 0F, 1F)
        );
        player.setAttached(MEOAttachments.PLAYER_BODY_INJURY,
                Math.clamp(player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0F)
                        + injuryMultiplier * bodyModifier / 5F, 0F, 1F)
        );
        player.setAttached(MEOAttachments.PLAYER_ARMS_INJURY,
                Math.clamp(player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0F)
                        + injuryMultiplier * armsModifier / 5F, 0F, 1F)
        );
        player.setAttached(MEOAttachments.PLAYER_LEGS_INJURY,
                Math.clamp(player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0F)
                        + injuryMultiplier * legsModifier / 5F, 0F, 1F)
        );
    }
}

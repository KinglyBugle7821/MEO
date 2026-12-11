package net.numerikal.meo.system.player;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.player.Player;
import net.numerikal.meo.data.MEODamageTypes;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.registry.misc.MEOEffects;
import net.numerikal.meo.util.MEOEffectManager;
import net.numerikal.meo.util.MEOMiniHelper;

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
    public static float getBaseRecoveryRate(float injury) {
        injury = Mth.clamp(injury, 0.0f, 1.0f);

        return 0.002f * ((float) Math.exp(-2.3f * injury));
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

        if (player.isSleeping() && player.getSleepTimer() == 99){
            headInjury = Math.max(0f, headInjury - 0.07f);
            bodyInjury = Math.max(0f, bodyInjury - 0.07f);
            armsInjury = Math.max(0f, armsInjury - 0.07f);
            legsInjury = Math.max(0f, legsInjury - 0.07f);
        }
        if ((player.isSprinting() || player.isJumping()) && legsInjury >= 0.4f) MEOMiniHelper.hurtServer(player, MEODamageTypes.BLEEDING_DAMAGE, 1);

        if (player.tickCount % 20 == 0){
            float playerActivityMod = player.isSprinting() ? 0f : 0.001f;
            float headBandageModifier = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_BANDAGED, false) ? 0.01f : 0f;
            float bodyBandageModifier = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_BANDAGED, false) ? 0.01f : 0f;
            float armsBandageModifier = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_BANDAGED, false) ? 0.01f : 0f;
            float legsBandageModifier = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_BANDAGED, false) ? 0.01f : 0f;

            float armsSplintModifier = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_SPLINTED, false) ? 0.01f : 0f;
            float legsSplintModifier = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_SPLINTED, false) ? 0.01f : 0f;

            if (headInjury > 0) headInjury =
                    Math.max(0f, headInjury  -
                            playerActivityMod -
                            headBandageModifier);
            if (bodyInjury > 0) bodyInjury =
                    Math.max(0f, bodyInjury -
                            playerActivityMod -
                            bodyBandageModifier);
            if (armsInjury > 0) armsInjury =
                    Math.max(0f, armsInjury -
                            playerActivityMod -
                            armsBandageModifier -
                            armsSplintModifier);
            if (legsInjury > 0) legsInjury =
                    Math.max(0f, legsInjury -
                            playerActivityMod -
                            legsBandageModifier -
                            legsSplintModifier);

            if (headInjury == 0) player.setAttached(MEOAttachments.PLAYER_HEAD_BANDAGED, false);
            if (bodyInjury == 0) player.setAttached(MEOAttachments.PLAYER_BODY_BANDAGED, false);
            if (armsInjury == 0) {
                player.setAttached(MEOAttachments.PLAYER_ARMS_BANDAGED, false);
                player.setAttached(MEOAttachments.PLAYER_ARMS_SPLINTED, false);
            }
            if (legsInjury == 0) {
                player.setAttached(MEOAttachments.PLAYER_LEGS_BANDAGED, false);
                player.setAttached(MEOAttachments.PLAYER_LEGS_SPLINTED, false);
            }
        }
        if (player.tickCount % 1200 == 0){
            float playerNutritionModifier = player.getAttachedOrElse(MEOAttachments.PROTEIN, 1f) * 0.03f;

            if (headInjury > 0) headInjury =
                    Math.max(0f, headInjury -
                            getBaseRecoveryRate(headInjury) -
                            playerNutritionModifier);
            if (bodyInjury > 0) bodyInjury =
                    Math.max(0f, bodyInjury -
                            getBaseRecoveryRate(bodyInjury) -
                            playerNutritionModifier);
            if (armsInjury > 0) armsInjury =
                    Math.max(0f, armsInjury -
                            getBaseRecoveryRate(armsInjury) -
                            playerNutritionModifier);
            if (legsInjury > 0) legsInjury =
                    Math.max(0f, legsInjury -
                            getBaseRecoveryRate(legsInjury) -
                            playerNutritionModifier);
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
                MEOEffectManager.addEffect(player, MEOEffects.INFECTION, 20 * 60 * 5, 0);
                nextInfection = 6000;
            }
            if (nextFever <= 0){
                MEOEffectManager.addEffect(player, MEOEffects.FEVER, 20 * 60 * 7, 0);
                nextFever = 8400;
            }
            if (nextInfection != infectionTick) player.setAttached(MEOAttachments.INFECTION_TICK, nextInfection);
            if (nextFever != feverTick) player.setAttached(MEOAttachments.FEVER_TICK, nextFever);
        } else {
            if (infectionTick != 6000) player.setAttached(MEOAttachments.INFECTION_TICK, 6000);
            if (feverTick != 8400) player.setAttached(MEOAttachments.FEVER_TICK, 8400);
        }
        int headSeverity = getInjurySeverity(headInjury);
        int bodySeverity = getInjurySeverity(bodyInjury);
        int armsSeverity = getInjurySeverity(armsInjury);
        int legsSeverity = getInjurySeverity(legsInjury);

        if (headSeverity > 0) MEOEffectManager.InjuryEffect.head(player, headSeverity);
        if (bodySeverity > 0) MEOEffectManager.InjuryEffect.body(player, bodySeverity);
        if (armsSeverity > 0) MEOEffectManager.InjuryEffect.arms(player, armsSeverity);
        if (legsSeverity > 0) MEOEffectManager.InjuryEffect.legs(player, legsSeverity);

        MEOAttachments.keepAttachmentInbound(player, MEOAttachments.PLAYER_HEAD_INJURY, 0f, 0f, 1f);
        MEOAttachments.keepAttachmentInbound(player, MEOAttachments.PLAYER_BODY_INJURY, 0f, 0f, 1f);
        MEOAttachments.keepAttachmentInbound(player, MEOAttachments.PLAYER_ARMS_INJURY, 0f, 0f, 1f);
        MEOAttachments.keepAttachmentInbound(player, MEOAttachments.PLAYER_LEGS_INJURY, 0f, 0f, 1f);
    }
    private static int getInjurySeverity(float injury) {
        if (injury >= 0.9f) return 3;
        if (injury >= 0.5f) return 2;
        if (injury >= 0.3f) return 1;

        return 0;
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

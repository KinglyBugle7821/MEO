package net.numerikal.meo.item;

import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.numerikal.meo.network.payload.PlayerAnimationPayload;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOMiniHelper;

public class BandageItem extends Item {
    private static final int REUSE_COOLDOWN_TICKS = 20 * 3;

    public BandageItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player.getCooldowns().isOnCooldown(this.getDefaultInstance())) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()){
            float headInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_INJURY, 0f);
            float bodyInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_INJURY, 0f);
            float armsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f);
            float legsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0f);

            boolean playerHeadBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_HEAD_BANDAGED, false);
            boolean playerBodyBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_BODY_BANDAGED, false);
            boolean playerArmsBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_BANDAGED, false);
            boolean playerLegsBandaged = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_BANDAGED, false);

            float max = Math.max(Math.max(headInjury, bodyInjury), Math.max(armsInjury, legsInjury));

            if (max == 0) return InteractionResult.PASS;
            if (max == headInjury && headInjury <= 0.4f && !playerHeadBandaged) {
                MEOMiniHelper.playAnimation(player, level, 15);
                player.setAttached(MEOAttachments.PLAYER_HEAD_BANDAGED, true);
                player.getItemInHand(hand).consume(1, player);
                player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                return InteractionResult.SUCCESS;
            }
            else if (max == bodyInjury && bodyInjury <= 0.4f && !playerBodyBandaged) {
                MEOMiniHelper.playAnimation(player, level, 16);
                player.setAttached(MEOAttachments.PLAYER_BODY_BANDAGED, true);
                player.getItemInHand(hand).consume(1, player);
                player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                return InteractionResult.SUCCESS;
            }
            else if (max == legsInjury && legsInjury <= 0.4f && !playerLegsBandaged) {
                MEOMiniHelper.playAnimation(player, level, 18);
                player.setAttached(MEOAttachments.PLAYER_LEGS_BANDAGED, true);
                player.getItemInHand(hand).consume(1, player);
                player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                return InteractionResult.SUCCESS;
            }
            else if (max == armsInjury && armsInjury <= 0.4f && !playerArmsBandaged){
                MEOMiniHelper.playAnimation(player, level, 17);
                player.setAttached(MEOAttachments.PLAYER_ARMS_BANDAGED, true);
                player.getItemInHand(hand).consume(1, player);
                player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

}

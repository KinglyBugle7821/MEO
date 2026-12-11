package net.numerikal.meo.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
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

            float[] injuries = {headInjury, bodyInjury, armsInjury, legsInjury};
            MEOMiniHelper.selectionSort(injuries);
            for (float injury : injuries) {
                if (injury == headInjury && !playerHeadBandaged && headInjury <= 0.4f && headInjury != 0f) {
                    MEOMiniHelper.playAnimation(player, level, 15);
                    player.setAttached(MEOAttachments.PLAYER_HEAD_BANDAGED, true);
                    player.getItemInHand(hand).consume(1, player);
                    player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                    break;
                } else if (injury == bodyInjury && !playerBodyBandaged && bodyInjury <= 0.4f && bodyInjury != 0f) {
                    MEOMiniHelper.playAnimation(player, level, 16);
                    player.setAttached(MEOAttachments.PLAYER_BODY_BANDAGED, true);
                    player.getItemInHand(hand).consume(1, player);
                    player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                    break;
                } else if (injury == armsInjury && !playerArmsBandaged && armsInjury <= 0.4f && armsInjury != 0f) {
                    MEOMiniHelper.playAnimation(player, level, 17);
                    player.setAttached(MEOAttachments.PLAYER_ARMS_BANDAGED, true);
                    player.getItemInHand(hand).consume(1, player);
                    player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                    break;
                } else if (injury == legsInjury && !playerLegsBandaged && legsInjury <= 0.4f && legsInjury != 0f) {
                    MEOMiniHelper.playAnimation(player, level, 18);
                    player.setAttached(MEOAttachments.PLAYER_LEGS_BANDAGED, true);
                    player.getItemInHand(hand).consume(1, player);
                    player.getCooldowns().addCooldown(this.getDefaultInstance(), REUSE_COOLDOWN_TICKS);
                    break;
                }
            }
        }
        return InteractionResult.PASS;
    }

}

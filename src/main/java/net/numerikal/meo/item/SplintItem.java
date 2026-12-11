package net.numerikal.meo.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.numerikal.meo.registry.misc.MEOAttachments;
import net.numerikal.meo.util.MEOMiniHelper;

public class SplintItem extends Item {
    public SplintItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player.getCooldowns().isOnCooldown(this.getDefaultInstance())) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()) {
            float armsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_INJURY, 0f);
            float legsInjury = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_INJURY, 0f);

            boolean armsSplinted = player.getAttachedOrElse(MEOAttachments.PLAYER_ARMS_SPLINTED, false);
            boolean legsSplinted = player.getAttachedOrElse(MEOAttachments.PLAYER_LEGS_SPLINTED, false);

            float[] injuries = {armsInjury, legsInjury};
            MEOMiniHelper.selectionSort(injuries);
            for (float injury : injuries) {
                if (injury == armsInjury && !armsSplinted && armsInjury > 0.6f) {
                    MEOMiniHelper.playAnimation(player, level, 17);
                    player.setAttached(MEOAttachments.PLAYER_ARMS_SPLINTED, true);
                    player.getItemInHand(hand).consume(1, player);
                    break;
                } else if (injury == legsInjury && !legsSplinted && legsInjury > 0.6f) {
                    MEOMiniHelper.playAnimation(player, level, 18);
                    player.setAttached(MEOAttachments.PLAYER_LEGS_SPLINTED, true);
                    player.getItemInHand(hand).consume(1, player);
                    break;
                }
            }
        }
        return InteractionResult.PASS;
    }
}

package net.numerikal.meo.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.util.MEOMiniHelper;

import java.util.List;

public class FrameLoomItem extends Item {
    private static final int USE_DURATION = 20 * 15;
    private static final int START_ANIMATION_TICKS = 15;

    public FrameLoomItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return USE_DURATION;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack loom = player.getItemInHand(hand);
        if (!loom.is(this) || !player.getOffhandItem().is(MEOTags.Items.YARNS) || player.getOffhandItem().getCount() < 3) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            MEOMiniHelper.playAnimation(player, level, 23);
        }
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack stack, int ticksRemaining) {
        if (!level.isClientSide() && user instanceof Player player
                && ticksRemaining == USE_DURATION - START_ANIMATION_TICKS) {
            MEOMiniHelper.playAnimation(player, level, 24);
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (user instanceof Player player && !level.isClientSide()) {
            ItemStack yarn = player.getOffhandItem();
            if (yarn.is(MEOTags.Items.YARNS)) {
                List<Item> yarns = MEOItems.YARN.asList();
                int yarnIndex = yarns.indexOf(yarn.getItem());
                if (yarnIndex >= 0 && yarnIndex < MEOItems.WOVEN_CLOTH.asList().size()) {
                    ItemStack wovenCloth = MEOItems.WOVEN_CLOTH.asList().get(yarnIndex).getDefaultInstance();
                    if (!player.getInventory().add(wovenCloth)) {
                        player.drop(wovenCloth, false);
                    }
                    yarn.consume(3, player);
                }
            }
            player.stopUsingItem();
            MEOMiniHelper.playAnimation(player, level, 25);
        }
        return stack;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity user, int timeLeft) {
        if (!level.isClientSide() && user instanceof Player player) {
            MEOMiniHelper.playAnimation(player, level, 25);
        }
        return false;
    }
}

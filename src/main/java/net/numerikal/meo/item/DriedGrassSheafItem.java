package net.numerikal.meo.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.numerikal.meo.registry.items.MEOItems;

public class DriedGrassSheafItem extends Item {
    public DriedGrassSheafItem(Properties properties) {
        super(properties);
    }


    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (entity instanceof Player player) {
            if (level instanceof ServerLevel serverLevel) {
                player.spawnAtLocation(serverLevel, MEOItems.TWINE.getDefaultInstance());
            }
            result.consume(1, player);
        }
        return result;
    }
}

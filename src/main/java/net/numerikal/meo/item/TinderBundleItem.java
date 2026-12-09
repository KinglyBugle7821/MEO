package net.numerikal.meo.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.numerikal.meo.registry.misc.MEOComponents;
import org.jspecify.annotations.Nullable;

public class TinderBundleItem extends Item {
    public TinderBundleItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if (owner.tickCount % 20 == 0) {
            int fireTime = stack.getOrDefault(MEOComponents.FIRE_TIME, 0);
            if (fireTime <= 0) return;

            int remainingFireTime = Math.max(0, fireTime - 20);
            stack.set(MEOComponents.FIRE_TIME, remainingFireTime);
            stack.set(MEOComponents.LIT, remainingFireTime > 0);
            if (remainingFireTime == 0) stack.shrink(1);
        }
    }
}

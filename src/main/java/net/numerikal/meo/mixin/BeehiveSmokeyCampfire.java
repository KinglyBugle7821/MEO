package net.numerikal.meo.mixin;

import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BeehiveBlock.class)
public class BeehiveSmokeyCampfire {
    @Redirect(
            method = "useItemOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/CampfireBlock;isSmokeyPos(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Z"
            )
    )
    private boolean meo$requireSmokeyCampfire(Level level, BlockPos pos) {
        return CampfireBlock.isSmokeyPos(level, pos)
                || net.numerikal.meo.block.CampfireBlock.isSmokeyPos(level, pos);
    }

    @Redirect(
            method = "useItemOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z",
                    ordinal = 0
            )
    )
    private boolean meo$acceptSwordForHoneyHarvest(ItemStack itemStack, Object item) {
        return itemStack.is((Item) item) || itemStack.is(ItemTags.SWORDS);
    }
}

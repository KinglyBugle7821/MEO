package net.numerikal.meo.client.renderer.renderstates;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.numerikal.meo.block.entity.CookingPotBlockEntity;

public class CookingPotBlockEntityRenderState extends BlockEntityRenderState {
    public final NonNullList<ItemStack> items = NonNullList.withSize(CookingPotBlockEntity.CONTAINER_SIZE, ItemStack.EMPTY);
    public int waterAmount;
}

package net.numerikal.meo.client.renderer.renderstates;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.numerikal.meo.block.entity.DryingTrayBlockEntity;

public class DryingTrayBlockEntityRenderState extends BlockEntityRenderState {
    public final NonNullList<ItemStack> items = NonNullList.withSize(DryingTrayBlockEntity.CONTAINER_SIZE, ItemStack.EMPTY);
}

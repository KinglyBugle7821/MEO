package net.numerikal.meo.client.renderer.renderstates;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.numerikal.meo.block.entity.CampfireBlockEntity;

public class CampfireBlockEntityRenderState extends BlockEntityRenderState {
    public final NonNullList<ItemStack> items = NonNullList.withSize(CampfireBlockEntity.CONTAINER_SIZE, ItemStack.EMPTY);
    public boolean canSmoke;
}
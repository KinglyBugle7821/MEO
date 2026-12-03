package net.numerikal.meo.client.renderer.renderstates;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.numerikal.meo.block.entity.StumpBlockEntity;

public class StumpBlockEntityRenderState extends BlockEntityRenderState {
    public final NonNullList<ItemStack> items = NonNullList.withSize(StumpBlockEntity.CONTAINER_SIZE, ItemStack.EMPTY);
    public Direction previousViewDirection;
    public Direction viewDirection;
    public double directionChangeTime;
    public float directionTransition;
}

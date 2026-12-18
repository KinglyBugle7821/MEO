package net.numerikal.meo.client.interaction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.MEO;
import net.numerikal.meo.block.ClayTableBlock;
import net.numerikal.meo.block.entity.StumpBlockEntity;
import net.numerikal.meo.block.property.PotteryTypes;
import net.numerikal.meo.client.managers.animation.MEOPlayerAnimations;
import net.numerikal.meo.client.managers.interaction.ClientInteraction;
import net.numerikal.meo.client.network.ClientBlockSync;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.interaction.InteractionConditions;
import net.numerikal.meo.registry.block.MEOBlocks;
import org.jspecify.annotations.Nullable;

public class ClientClayShapingInteraction extends ClientInteraction {
    public static final Identifier ID = MEO.id("clay_shaping");
    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public Identifier getStartAnimation() {
        return MEOPlayerAnimations.CLAY_TABLE_SHAPING;
    }

    @Override
    public boolean canStart(Minecraft client, LocalPlayer player) {
        if (client.level == null) return false;
        BlockState tableState = InteractionConditions.getFrontBlockState(client.level, player);
        BlockPos potteryPos = new BlockPos(
                InteractionConditions.getFrontBlockPos(player).getX(),
                InteractionConditions.getFrontBlockPos(player).getY() + 1,
                InteractionConditions.getFrontBlockPos(player).getZ()
        );
        BlockState potteryState = client.level.getBlockState(potteryPos);
        if (!tableState.is(MEOBlocks.CLAY_TABLE)) return false;

        boolean isPotteryPresent =
                (tableState.getValue(ClayTableBlock.POTTERY_TYPE) != PotteryTypes.BLANK) ||
                        (potteryState.is(MEOTags.Blocks.UNFIRED_POTTERY) && tableState.getValue(ClayTableBlock.POTTERY_TYPE) == PotteryTypes.BLANK);

        return client.level != null
                && InteractionConditions.isFacingBlock(client.level, player, MEOBlocks.CLAY_TABLE)
                && player.getMainHandItem().isEmpty()
                && isPotteryPresent;
    }

    @Override
    public void onStart(Minecraft client, LocalPlayer player) {
        if (client.level == null) return;
        BlockPos potteryPos = new BlockPos(
                InteractionConditions.getFrontBlockPos(player).getX(),
                InteractionConditions.getFrontBlockPos(player).getY() + 1,
                InteractionConditions.getFrontBlockPos(player).getZ()
        );
        BlockPos tablePos = InteractionConditions.getFrontBlockPos(player);

        BlockState potteryState = client.level.getBlockState(potteryPos);
        BlockState tableState = InteractionConditions.getFrontBlockState(client.level, player);
        if (tableState.getValue(ClayTableBlock.POTTERY_TYPE) == PotteryTypes.CLUMP) {
            ClientBlockSync.placeBlockAndSync(potteryPos, MEOBlocks.UNFIRED_CLAY_COOKING_POT);
            ClientBlockSync.placeBlockAndSync(tablePos, tableState.setValue(ClayTableBlock.POTTERY_TYPE, PotteryTypes.BLANK));
        } else {
            if (potteryState.is(MEOBlocks.UNFIRED_CLAY_COOKING_POT))
                ClientBlockSync.placeBlockAndSync(potteryPos, MEOBlocks.UNFIRED_CLAY_JUG);
            else if (potteryState.is(MEOBlocks.UNFIRED_CLAY_JUG))
                ClientBlockSync.placeBlockAndSync(potteryPos, MEOBlocks.UNFIRED_CLAY_BOWL);
            else if (potteryState.is(MEOBlocks.UNFIRED_CLAY_BOWL))
                ClientBlockSync.placeBlockAndSync(potteryPos, MEOBlocks.UNFIRED_CLAY_POTTERY_LID);
            else ClientBlockSync.placeBlockAndSync(potteryPos, MEOBlocks.UNFIRED_CLAY_COOKING_POT);
        }
    }
}

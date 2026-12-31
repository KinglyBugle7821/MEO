package net.numerikal.meo.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.trunkplacers.DarkOakTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.numerikal.meo.registry.block.MEOBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TreeFeature.class)
public abstract class NaturalTreeStumpMixin {
    @Inject(method = "place", at = @At("RETURN"))
    private void meo$placeStump(FeaturePlaceContext<TreeConfiguration> context, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue()) return;

        var level = context.level();
        var origin = context.origin();
        var config = context.config();
        var logState = config.trunkProvider.getState(level, context.random(), origin);
        Block stump = stumpFor(logState.getBlock());
        if (stump == null) return;

        level.setBlock(origin, stump.defaultBlockState(), Block.UPDATE_ALL);

        if (config.trunkPlacer instanceof GiantTrunkPlacer || config.trunkPlacer instanceof DarkOakTrunkPlacer) {
            BlockPos[] extraBasePositions = {
                    origin.east(),
                    origin.south(),
                    origin.east().south()
            };
            for (BlockPos pos : extraBasePositions) {
                if (stumpFor(level.getBlockState(pos).getBlock()) == stump) {
                    level.setBlock(pos, stump.defaultBlockState(), Block.UPDATE_ALL);
                }
            }
        }
    }

    private static Block stumpFor(Block log) {
        if (log == Blocks.OAK_LOG || log == Blocks.STRIPPED_OAK_LOG) return MEOBlocks.OAK_STUMP;
        if (log == Blocks.SPRUCE_LOG || log == Blocks.STRIPPED_SPRUCE_LOG) return MEOBlocks.SPRUCE_STUMP;
        if (log == Blocks.BIRCH_LOG || log == Blocks.STRIPPED_BIRCH_LOG) return MEOBlocks.BIRCH_STUMP;
        if (log == Blocks.JUNGLE_LOG || log == Blocks.STRIPPED_JUNGLE_LOG) return MEOBlocks.JUNGLE_STUMP;
        if (log == Blocks.ACACIA_LOG || log == Blocks.STRIPPED_ACACIA_LOG) return MEOBlocks.ACACIA_STUMP;
        if (log == Blocks.DARK_OAK_LOG || log == Blocks.STRIPPED_DARK_OAK_LOG) return MEOBlocks.DARK_OAK_STUMP;
        if (log == Blocks.MANGROVE_LOG || log == Blocks.STRIPPED_MANGROVE_LOG) return MEOBlocks.MANGROVE_STUMP;
        if (log == Blocks.CHERRY_LOG || log == Blocks.STRIPPED_CHERRY_LOG) return MEOBlocks.CHERRY_STUMP;
        if (log == Blocks.PALE_OAK_LOG || log == Blocks.STRIPPED_PALE_OAK_LOG) return MEOBlocks.PALE_OAK_STUMP;
        if (log == Blocks.WARPED_STEM || log == Blocks.STRIPPED_WARPED_STEM) return MEOBlocks.WARPED_STUMP;
        if (log == Blocks.CRIMSON_STEM || log == Blocks.STRIPPED_CRIMSON_STEM) return MEOBlocks.CRIMSON_STUMP;
        return null;
    }
}

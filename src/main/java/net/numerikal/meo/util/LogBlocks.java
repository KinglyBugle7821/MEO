package net.numerikal.meo.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class LogBlocks {
    public enum RealLogs {
        OAK_LOG("oak_log", Blocks.OAK_LOG, MEOBlocks.BREAKING_OAK_LOG, MEOBlocks.OAK_STUMP, Blocks.OAK_LEAVES, MEOItems.OAK_LOG_ITEM, MEOItems.OAK_PLANK),
        SPRUCE_LOG("spruce_log", Blocks.SPRUCE_LOG, MEOBlocks.BREAKING_SPRUCE_LOG, MEOBlocks.SPRUCE_STUMP, Blocks.SPRUCE_LEAVES, MEOItems.SPRUCE_LOG_ITEM, MEOItems.SPRUCE_PLANK),
        BIRCH_LOG("birch_log", Blocks.BIRCH_LOG, MEOBlocks.BREAKING_BIRCH_LOG, MEOBlocks.BIRCH_STUMP, Blocks.BIRCH_LEAVES, MEOItems.BIRCH_LOG_ITEM, MEOItems.BIRCH_PLANK),
        JUNGLE_LOG("jungle_log", Blocks.JUNGLE_LOG, MEOBlocks.BREAKING_JUNGLE_LOG, MEOBlocks.JUNGLE_STUMP, Blocks.JUNGLE_LEAVES, MEOItems.JUNGLE_LOG_ITEM, MEOItems.JUNGLE_PLANK),
        ACACIA_LOG("acacia_log", Blocks.ACACIA_LOG, MEOBlocks.BREAKING_ACACIA_LOG, MEOBlocks.ACACIA_STUMP, Blocks.ACACIA_LEAVES, MEOItems.ACACIA_LOG_ITEM, MEOItems.ACACIA_PLANK),
        DARK_OAK_LOG("dark_oak_log", Blocks.DARK_OAK_LOG, MEOBlocks.BREAKING_DARK_OAK_LOG, MEOBlocks.DARK_OAK_STUMP, Blocks.DARK_OAK_LEAVES, MEOItems.DARK_OAK_LOG_ITEM, MEOItems.DARK_OAK_PLANK),
        MANGROVE_LOG("mangrove_log", Blocks.MANGROVE_LOG, MEOBlocks.BREAKING_MANGROVE_LOG, MEOBlocks.MANGROVE_STUMP, Blocks.MANGROVE_LEAVES, MEOItems.MANGROVE_LOG_ITEM, MEOItems.MANGROVE_PLANK),
        CHERRY_LOG("cherry_log", Blocks.CHERRY_LOG, MEOBlocks.BREAKING_CHERRY_LOG, MEOBlocks.CHERRY_STUMP, Blocks.CHERRY_LEAVES, MEOItems.CHERRY_LOG_ITEM, MEOItems.CHERRY_PLANK),
        PALE_OAK_LOG("pale_oak_log", Blocks.PALE_OAK_LOG, MEOBlocks.BREAKING_PALE_OAK_LOG, MEOBlocks.PALE_OAK_STUMP, Blocks.PALE_OAK_LEAVES, MEOItems.PALE_OAK_LOG_ITEM, MEOItems.PALE_OAK_PLANK),
        WARPED_STEM("warped_stem", Blocks.WARPED_STEM, MEOBlocks.BREAKING_WARPED_STEM, MEOBlocks.WARPED_STUMP, Blocks.WARPED_WART_BLOCK, MEOItems.WARPED_LOG_ITEM, MEOItems.WARPED_PLANK),
        CRIMSON_STEM("crimson_stem", Blocks.CRIMSON_STEM, MEOBlocks.BREAKING_CRIMSON_STEM, MEOBlocks.CRIMSON_STUMP, Blocks.NETHER_WART_BLOCK, MEOItems.CRIMSON_LOG_ITEM, MEOItems.CRIMSON_PLANK);

        private final Block leavesBlock;
        private final Block stumpBlock;
        private final Block logBlock;
        private final Block breakingLogBlock;
        private final String id;
        private final Item logItem;
        private final Item plank;

        RealLogs(String id, Block logBlock, Block breakingLogBlock, Block stumpBlock, Block leavesBlock, Item logItem, Item plank) {
            this.leavesBlock = leavesBlock;
            this.stumpBlock = stumpBlock;
            this.logBlock = logBlock;
            this.breakingLogBlock = breakingLogBlock;
            this.id = id;
            this.logItem = logItem;
            this.plank = plank;
        }

        public Block getLeavesBlock() {
            return leavesBlock;
        }

        public Block getStumpBlock() {
            return stumpBlock;
        }

        public Block getBreakingLogBlock() {
            return breakingLogBlock;
        }

        public Block getLogBlock() {
            return logBlock;
        }

        public String getId() {
            return id;
        }

        public Item getLogItem() {
            return logItem;
        }

        public Item getPlank() {
            return plank;
        }
    }
}

package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.numerikal.meo.block.BreakingLogBlock;
import net.numerikal.meo.block.BreakingStumpBlock;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class MEOWoodBreakingEvent {
    private static final int WOOD_DEGRADATION_AMOUNT = 1;
    private static final int COPPER_DEGRADATION_AMOUNT = 2;
    private static final int IRON_DEGRADATION_AMOUNT = 3;

    private record LogDegradation(Block log, Block breakingLog, Item bark, Item woodChip) {}

    private static final LogDegradation[] LOG_DEGRADATIONS = {
            new LogDegradation(MEOBlocks.OAK_STUMP, MEOBlocks.BREAKING_OAK_STUMP, MEOItems.OAK_BARK, MEOItems.OAK_WOOD_CHIP),
            new LogDegradation(MEOBlocks.SPRUCE_STUMP, MEOBlocks.BREAKING_SPRUCE_STUMP, MEOItems.SPRUCE_BARK, MEOItems.SPRUCE_WOOD_CHIP),
            new LogDegradation(MEOBlocks.BIRCH_STUMP, MEOBlocks.BREAKING_BIRCH_STUMP, MEOItems.BIRCH_BARK, MEOItems.BIRCH_WOOD_CHIP),
            new LogDegradation(MEOBlocks.JUNGLE_STUMP, MEOBlocks.BREAKING_JUNGLE_STUMP, MEOItems.JUNGLE_BARK, MEOItems.JUNGLE_WOOD_CHIP),
            new LogDegradation(MEOBlocks.ACACIA_STUMP, MEOBlocks.BREAKING_ACACIA_STUMP, MEOItems.ACACIA_BARK, MEOItems.ACACIA_WOOD_CHIP),
            new LogDegradation(MEOBlocks.DARK_OAK_STUMP, MEOBlocks.BREAKING_DARK_OAK_STUMP, MEOItems.DARK_OAK_BARK, MEOItems.DARK_OAK_WOOD_CHIP),
            new LogDegradation(MEOBlocks.MANGROVE_STUMP, MEOBlocks.BREAKING_MANGROVE_STUMP, MEOItems.MANGROVE_BARK, MEOItems.MANGROVE_WOOD_CHIP),
            new LogDegradation(MEOBlocks.CHERRY_STUMP, MEOBlocks.BREAKING_CHERRY_STUMP, MEOItems.CHERRY_BARK, MEOItems.CHERRY_WOOD_CHIP),
            new LogDegradation(MEOBlocks.PALE_OAK_STUMP, MEOBlocks.BREAKING_PALE_OAK_STUMP, MEOItems.PALE_OAK_BARK, MEOItems.PALE_OAK_WOOD_CHIP),
            new LogDegradation(MEOBlocks.WARPED_STUMP, MEOBlocks.BREAKING_WARPED_STUMP, MEOItems.WARPED_BARK, MEOItems.WARPED_WOOD_CHIP),
            new LogDegradation(MEOBlocks.CRIMSON_STUMP, MEOBlocks.BREAKING_CRIMSON_STUMP, MEOItems.CRIMSON_BARK, MEOItems.CRIMSON_WOOD_CHIP),

            new LogDegradation(Blocks.OAK_LOG, MEOBlocks.BREAKING_OAK_LOG, MEOItems.OAK_BARK, MEOItems.OAK_WOOD_CHIP),
            new LogDegradation(Blocks.SPRUCE_LOG, MEOBlocks.BREAKING_SPRUCE_LOG, MEOItems.SPRUCE_BARK, MEOItems.SPRUCE_WOOD_CHIP),
            new LogDegradation(Blocks.BIRCH_LOG, MEOBlocks.BREAKING_BIRCH_LOG, MEOItems.BIRCH_BARK, MEOItems.BIRCH_WOOD_CHIP),
            new LogDegradation(Blocks.JUNGLE_LOG, MEOBlocks.BREAKING_JUNGLE_LOG, MEOItems.JUNGLE_BARK, MEOItems.JUNGLE_WOOD_CHIP),
            new LogDegradation(Blocks.ACACIA_LOG, MEOBlocks.BREAKING_ACACIA_LOG, MEOItems.ACACIA_BARK, MEOItems.ACACIA_WOOD_CHIP),
            new LogDegradation(Blocks.DARK_OAK_LOG, MEOBlocks.BREAKING_DARK_OAK_LOG, MEOItems.DARK_OAK_BARK, MEOItems.DARK_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.MANGROVE_LOG, MEOBlocks.BREAKING_MANGROVE_LOG, MEOItems.MANGROVE_BARK, MEOItems.MANGROVE_WOOD_CHIP),
            new LogDegradation(Blocks.CHERRY_LOG, MEOBlocks.BREAKING_CHERRY_LOG, MEOItems.CHERRY_BARK, MEOItems.CHERRY_WOOD_CHIP),
            new LogDegradation(Blocks.PALE_OAK_LOG, MEOBlocks.BREAKING_PALE_OAK_LOG, MEOItems.PALE_OAK_BARK, MEOItems.PALE_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.WARPED_STEM, MEOBlocks.BREAKING_WARPED_STEM, MEOItems.WARPED_BARK, MEOItems.WARPED_WOOD_CHIP),
            new LogDegradation(Blocks.CRIMSON_STEM, MEOBlocks.BREAKING_CRIMSON_STEM, MEOItems.CRIMSON_BARK, MEOItems.CRIMSON_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_OAK_LOG, MEOBlocks.BREAKING_OAK_LOG, MEOItems.OAK_WOOD_CHIP, MEOItems.OAK_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_SPRUCE_LOG, MEOBlocks.BREAKING_SPRUCE_LOG, MEOItems.SPRUCE_WOOD_CHIP, MEOItems.SPRUCE_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_BIRCH_LOG, MEOBlocks.BREAKING_BIRCH_LOG, MEOItems.BIRCH_WOOD_CHIP, MEOItems.BIRCH_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_JUNGLE_LOG, MEOBlocks.BREAKING_JUNGLE_LOG, MEOItems.JUNGLE_WOOD_CHIP, MEOItems.JUNGLE_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_ACACIA_LOG, MEOBlocks.BREAKING_ACACIA_LOG, MEOItems.ACACIA_WOOD_CHIP, MEOItems.ACACIA_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_DARK_OAK_LOG, MEOBlocks.BREAKING_DARK_OAK_LOG, MEOItems.DARK_OAK_WOOD_CHIP, MEOItems.DARK_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_MANGROVE_LOG, MEOBlocks.BREAKING_MANGROVE_LOG, MEOItems.MANGROVE_WOOD_CHIP, MEOItems.MANGROVE_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_CHERRY_LOG, MEOBlocks.BREAKING_CHERRY_LOG, MEOItems.CHERRY_WOOD_CHIP, MEOItems.CHERRY_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_PALE_OAK_LOG, MEOBlocks.BREAKING_PALE_OAK_LOG, MEOItems.PALE_OAK_WOOD_CHIP, MEOItems.PALE_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_WARPED_STEM, MEOBlocks.BREAKING_WARPED_STEM, MEOItems.WARPED_WOOD_CHIP, MEOItems.WARPED_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_CRIMSON_STEM, MEOBlocks.BREAKING_CRIMSON_STEM, MEOItems.CRIMSON_WOOD_CHIP, MEOItems.CRIMSON_WOOD_CHIP),
            new LogDegradation(Blocks.OAK_WOOD, MEOBlocks.BREAKING_OAK_LOG, MEOItems.OAK_BARK, MEOItems.OAK_WOOD_CHIP),
            new LogDegradation(Blocks.SPRUCE_WOOD, MEOBlocks.BREAKING_SPRUCE_LOG, MEOItems.SPRUCE_BARK, MEOItems.SPRUCE_WOOD_CHIP),
            new LogDegradation(Blocks.BIRCH_WOOD, MEOBlocks.BREAKING_BIRCH_LOG, MEOItems.BIRCH_BARK, MEOItems.BIRCH_WOOD_CHIP),
            new LogDegradation(Blocks.JUNGLE_WOOD, MEOBlocks.BREAKING_JUNGLE_LOG, MEOItems.JUNGLE_BARK, MEOItems.JUNGLE_WOOD_CHIP),
            new LogDegradation(Blocks.ACACIA_WOOD, MEOBlocks.BREAKING_ACACIA_LOG, MEOItems.ACACIA_BARK, MEOItems.ACACIA_WOOD_CHIP),
            new LogDegradation(Blocks.DARK_OAK_WOOD, MEOBlocks.BREAKING_DARK_OAK_LOG, MEOItems.DARK_OAK_BARK, MEOItems.DARK_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.MANGROVE_WOOD, MEOBlocks.BREAKING_MANGROVE_LOG, MEOItems.MANGROVE_BARK, MEOItems.MANGROVE_WOOD_CHIP),
            new LogDegradation(Blocks.CHERRY_WOOD, MEOBlocks.BREAKING_CHERRY_LOG, MEOItems.CHERRY_BARK, MEOItems.CHERRY_WOOD_CHIP),
            new LogDegradation(Blocks.PALE_OAK_WOOD, MEOBlocks.BREAKING_PALE_OAK_LOG, MEOItems.PALE_OAK_BARK, MEOItems.PALE_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.WARPED_HYPHAE, MEOBlocks.BREAKING_WARPED_STEM, MEOItems.WARPED_BARK, MEOItems.WARPED_WOOD_CHIP),
            new LogDegradation(Blocks.CRIMSON_HYPHAE, MEOBlocks.BREAKING_CRIMSON_STEM, MEOItems.CRIMSON_BARK, MEOItems.CRIMSON_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_OAK_WOOD, MEOBlocks.BREAKING_OAK_LOG, MEOItems.OAK_WOOD_CHIP, MEOItems.OAK_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_SPRUCE_WOOD, MEOBlocks.BREAKING_SPRUCE_LOG, MEOItems.SPRUCE_WOOD_CHIP, MEOItems.SPRUCE_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_BIRCH_WOOD, MEOBlocks.BREAKING_BIRCH_LOG, MEOItems.BIRCH_WOOD_CHIP, MEOItems.BIRCH_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_JUNGLE_WOOD, MEOBlocks.BREAKING_JUNGLE_LOG, MEOItems.JUNGLE_WOOD_CHIP, MEOItems.JUNGLE_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_ACACIA_WOOD, MEOBlocks.BREAKING_ACACIA_LOG, MEOItems.ACACIA_WOOD_CHIP, MEOItems.ACACIA_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_DARK_OAK_WOOD, MEOBlocks.BREAKING_DARK_OAK_LOG, MEOItems.DARK_OAK_WOOD_CHIP, MEOItems.DARK_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_MANGROVE_WOOD, MEOBlocks.BREAKING_MANGROVE_LOG, MEOItems.MANGROVE_WOOD_CHIP, MEOItems.MANGROVE_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_CHERRY_WOOD, MEOBlocks.BREAKING_CHERRY_LOG, MEOItems.CHERRY_WOOD_CHIP, MEOItems.CHERRY_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_PALE_OAK_WOOD, MEOBlocks.BREAKING_PALE_OAK_LOG, MEOItems.PALE_OAK_WOOD_CHIP, MEOItems.PALE_OAK_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_WARPED_HYPHAE, MEOBlocks.BREAKING_WARPED_STEM, MEOItems.WARPED_WOOD_CHIP, MEOItems.WARPED_WOOD_CHIP),
            new LogDegradation(Blocks.STRIPPED_CRIMSON_HYPHAE, MEOBlocks.BREAKING_CRIMSON_STEM, MEOItems.CRIMSON_WOOD_CHIP, MEOItems.CRIMSON_WOOD_CHIP)
    };
    public MEOWoodBreakingEvent(){
        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, be) -> {
            ItemStack tool = player.getMainHandItem();

            ItemEnchantments enchantments = tool.getOrDefault(
                    DataComponents.ENCHANTMENTS,
                    ItemEnchantments.EMPTY
            );

            boolean hasSilkTouch = enchantments.getLevel(
                    level.registryAccess()
                            .lookupOrThrow(Registries.ENCHANTMENT)
                            .getOrThrow(Enchantments.SILK_TOUCH)
            ) > 0;
            if (player.isCreative() || hasSilkTouch) return true;

            for (LogDegradation entry : LOG_DEGRADATIONS) {
                if (!state.is(entry.log()) && !state.is(entry.breakingLog())) continue;

                if (!tool.is(ItemTags.AXES)) {
                    return degradeLog(WOOD_DEGRADATION_AMOUNT, state, entry.log(), entry.breakingLog(), level, pos, player);
                }

                int degradationAmount = getAxeDegradationAmount(tool);
                if (degradationAmount == 0) return true;

                spawnAxeDrops(tool, state, state.is(entry.breakingLog()), entry.bark(), entry.woodChip(), level, pos);
                return degradeLog(degradationAmount, state, entry.log(), entry.breakingLog(), level, pos, player);
            }
            return true;
        });
    }

    private int getAxeDegradationAmount(ItemStack tool) {
        if (tool.is(MEOTags.Items.WOOD_LEVEL_AXE)) return WOOD_DEGRADATION_AMOUNT;
        if (tool.is(MEOTags.Items.COPPER_LEVEL_AXE)) return COPPER_DEGRADATION_AMOUNT;
        if (tool.is(MEOTags.Items.IRON_LEVEL_AXE)) return IRON_DEGRADATION_AMOUNT;
        return 0;
    }

    private void spawnAxeDrops(ItemStack tool, BlockState state, boolean breakingLog, Item bark, Item woodChip, Level level, BlockPos pos) {
        if (!breakingLog) {
            int chips = tool.is(MEOTags.Items.IRON_LEVEL_AXE) ? 2
                    : tool.is(MEOTags.Items.COPPER_LEVEL_AXE) ? 1 : 0;
            spawnItem(bark, 1, level, pos);
            if (chips > 0) spawnItem(woodChip, chips, level, pos);
            return;
        }

        int stage = logStumpHandler(state);
        if (stage == 0) return;
        if (stage == 3) {
            spawnItem(Items.STICK, 1, level, pos);
            return;
        }

        if (tool.is(MEOTags.Items.WOOD_LEVEL_AXE)) {
            spawnItem(woodChip, 1, level, pos);
        } else if (tool.is(MEOTags.Items.COPPER_LEVEL_AXE)) {
            if (stage == 1) spawnItem(woodChip, 2, level, pos);
            else {
                spawnItem(woodChip, 1, level, pos);
                spawnItem(Items.STICK, 1, level, pos);
            }
        } else {
            if (stage == 1) spawnItem(woodChip, 2, level, pos);
            else spawnItem(woodChip, 1, level, pos);
            spawnItem(Items.STICK, 1, level, pos);
        }
    }

    public int logStumpHandler(BlockState state){
        return state.is(MEOTags.Blocks.BREAKING_LOGS) ? state.getValue(BreakingLogBlock.BREAKING_STAGE) :
                state.is(MEOTags.Blocks.BREAKING_STUMPS) ? state.getValue(BreakingStumpBlock.BREAKING_STAGE) : 0;
    }
    public boolean degradeLog(int degradationAmount, BlockState state, Block log, Block breakingLog, Level level, BlockPos pos, Player player){
        int degradation = state.is(log) ? degradationAmount :
                state.is(breakingLog) ? logStumpHandler(state) + degradationAmount : 0;
        if (degradation >= 4) return true;
        else {
            BlockState breakingState = breakingLog.defaultBlockState();
            if (breakingState.hasProperty(BreakingLogBlock.AXIS) && state.hasProperty(BreakingLogBlock.AXIS)) {
                breakingState = breakingState.setValue(BreakingLogBlock.AXIS, state.getValue(BreakingLogBlock.AXIS));
            }
            IntegerProperty stageProperty = breakingLog instanceof BreakingStumpBlock
                    ? BreakingStumpBlock.BREAKING_STAGE : BreakingLogBlock.BREAKING_STAGE;
            level.setBlock(
                    pos,
                    breakingState.setValue(stageProperty, degradation),
                    Block.UPDATE_ALL);
            if (!player.getMainHandItem().isEmpty()) player.getMainHandItem().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
        }
        return false;
    }
    public void spawnItem(Item item, int amount, Level level, BlockPos pos){
        if (level.isClientSide()) return;
        for (int i = 0; i < amount; i++){
            ItemEntity itemEntity = new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), item.getDefaultInstance());

            level.addFreshEntity(itemEntity);
        }
    }
}

package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.numerikal.meo.block.BreakingStoneBlock;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class MEOStoneBreakingEvent {
    private static final int WOOD_DEGRADATION_AMOUNT = 1;
    private static final int COPPER_DEGRADATION_AMOUNT = 2;
    private static final int IRON_DEGRADATION_AMOUNT = 3;

    private record StoneDegradation(Block stone, Block breakingStone, Block cobblestone) {}

    private static final StoneDegradation[] STONE_DEGRADATIONS = {
            new StoneDegradation(Blocks.STONE, MEOBlocks.BREAKING_STONE, Blocks.COBBLESTONE),
            new StoneDegradation(Blocks.DEEPSLATE, MEOBlocks.BREAKING_DEEPSLATE, Blocks.COBBLED_DEEPSLATE)
    };

    public MEOStoneBreakingEvent(){
        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, be) -> {
            ItemStack tool = player.getMainHandItem();

            if (player.isCreative() || hasSilkTouch(tool, level)) return true;

            for (StoneDegradation entry : STONE_DEGRADATIONS) {
                if (!isStoneVariant(state, entry)) continue;
                Block stone = entry.stone();
                Block breakingStone = entry.breakingStone();
                Block cobblestone = entry.cobblestone();
                if (tool.is(MEOTags.Items.WOOD_LEVEL_PICKAXE))
                    return degradeStone(WOOD_DEGRADATION_AMOUNT, state, stone, cobblestone, breakingStone, level, pos, player);
                else if (tool.is(MEOTags.Items.COPPER_LEVEL_PICKAXE))
                    return degradeStone(COPPER_DEGRADATION_AMOUNT, state, stone, cobblestone, breakingStone, level, pos, player);
                else if (tool.is(MEOTags.Items.IRON_LEVEL_PICKAXE))
                    return degradeStone(IRON_DEGRADATION_AMOUNT, state, stone, cobblestone, breakingStone, level, pos, player);
                else if (tool.is(MEOTags.Items.DIAMOND_LEVEL_PICKAXE)) return true;
                else
                    return degradeStone(WOOD_DEGRADATION_AMOUNT, state, stone, cobblestone, breakingStone, level, pos, player);
            }
            return true;
        });
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, be) -> {
            ItemStack tool = player.getMainHandItem();

            if (!hasSilkTouch(tool, level)) {
                if (state.is(MEOTags.Blocks.STONE_ORES)) {
                    level.setBlock(pos, Blocks.STONE.defaultBlockState(), Block.UPDATE_ALL);
                }
                if (state.is(MEOTags.Blocks.DEEPSLATE_ORES)) {
                    level.setBlock(pos, Blocks.DEEPSLATE.defaultBlockState(), Block.UPDATE_ALL);
                }
                if (state.is(MEOTags.Blocks.NETHER_ORES)) {
                    level.setBlock(pos, Blocks.NETHERRACK.defaultBlockState(), Block.UPDATE_ALL);
                }
            }
        });
    }

    private static boolean hasSilkTouch(ItemStack tool, Level level) {
        ItemEnchantments enchantments = tool.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        return enchantments.getLevel(level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.SILK_TOUCH)) > 0;
    }

    private static boolean isStoneVariant(BlockState state, StoneDegradation entry) {
        return state.is(entry.stone()) || state.is(entry.breakingStone()) || state.is(entry.cobblestone());
    }
    public boolean degradeStone(int degradationAmount, BlockState state, Block stone, Block cobblestone, Block breakingStone, Level level, BlockPos pos, Player player){
        int degradation = state.is(stone) ? degradationAmount :
                state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 1 ? 1 + degradationAmount :
                state.is(cobblestone) ? 2 + degradationAmount:
                state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 2 ? 3 + degradationAmount : 0;
        switch (degradation){
            case 1 -> level.setBlock(pos, breakingStone.withPropertiesOf(state)
                            .setValue(BreakingStoneBlock.BREAKING_STAGE,
                            1), Block.UPDATE_ALL);
            case 2 -> level.setBlock(pos,
                    cobblestone.defaultBlockState(), Block.UPDATE_ALL);
            case 3 -> level.setBlock(pos, breakingStone.withPropertiesOf(state)
                            .setValue(BreakingStoneBlock.BREAKING_STAGE,
                            2), Block.UPDATE_ALL);
            default -> {
                if (player.getMainHandItem().is(ItemTags.PICKAXES)) {
                    switch (degradationAmount) {
                        case COPPER_DEGRADATION_AMOUNT -> spawnItem(MEOItems.PEBBLE, 1, level, pos);
                        case IRON_DEGRADATION_AMOUNT -> {
                            if (state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 1) {
                                spawnItem(MEOItems.PEBBLE, 2, level, pos);
                            }
                        }
                    }
                    spawnItem(MEOItems.ROCK, 1, level, pos);
                }
                return true;
            }
        }
        switch (degradationAmount){
            case WOOD_DEGRADATION_AMOUNT -> {
                if (state.is(stone)) spawnItem(MEOItems.PEBBLE, 1, level, pos);
                else if (state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 1) spawnItem(MEOItems.PEBBLE, 1, level, pos);
                else if (state.is(cobblestone)) spawnItem(MEOItems.PEBBLE, 1, level, pos);
            }
            case COPPER_DEGRADATION_AMOUNT -> {
                if (state.is(stone)) spawnItem(MEOItems.PEBBLE, 2, level, pos);
                else if (state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 1) spawnItem(MEOItems.PEBBLE, 2, level, pos);
                else if (state.is(cobblestone)) {
                    spawnItem(MEOItems.ROCK, 1, level, pos);
                }
                else if (state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 2) spawnItem(MEOItems.ROCK, 1, level, pos);
            }
            case IRON_DEGRADATION_AMOUNT -> {
                if (state.is(stone)) spawnItem(MEOItems.PEBBLE, 3, level, pos);
                else if (state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 1) {
                    spawnItem(MEOItems.PEBBLE, 2, level, pos);
                    spawnItem(MEOItems.ROCK, 1, level, pos);
                }
                else if (state.is(cobblestone)) {
                    spawnItem(MEOItems.ROCK, 1, level, pos);
                }
                else if (state.is(breakingStone) && state.getValue(BreakingStoneBlock.BREAKING_STAGE) == 2) spawnItem(MEOItems.ROCK, 1, level, pos);
            }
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

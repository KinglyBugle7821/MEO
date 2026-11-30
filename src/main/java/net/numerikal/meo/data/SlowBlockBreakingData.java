package net.numerikal.meo.data;

import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.numerikal.meo.registry.block.MEOBlockItemIds;

import java.util.Set;

public final class SlowBlockBreakingData {
    private SlowBlockBreakingData() {}

    public static final Set<ResourceKey<Block>> LOGS = Set.of(
            // OAK
            BlockItemIds.OAK_LOG.block(),
            BlockItemIds.STRIPPED_OAK_LOG.block(),
            BlockItemIds.OAK_WOOD.block(),
            BlockItemIds.STRIPPED_OAK_WOOD.block(),

            // SPRUCE
            BlockItemIds.SPRUCE_LOG.block(),
            BlockItemIds.STRIPPED_SPRUCE_LOG.block(),
            BlockItemIds.SPRUCE_WOOD.block(),
            BlockItemIds.STRIPPED_SPRUCE_WOOD.block(),

            // BIRCH
            BlockItemIds.BIRCH_LOG.block(),
            BlockItemIds.STRIPPED_BIRCH_LOG.block(),
            BlockItemIds.BIRCH_WOOD.block(),
            BlockItemIds.STRIPPED_BIRCH_WOOD.block(),

            // JUNGLE
            BlockItemIds.JUNGLE_LOG.block(),
            BlockItemIds.STRIPPED_JUNGLE_LOG.block(),
            BlockItemIds.JUNGLE_WOOD.block(),
            BlockItemIds.STRIPPED_JUNGLE_WOOD.block(),

            // ACACIA
            BlockItemIds.ACACIA_LOG.block(),
            BlockItemIds.STRIPPED_ACACIA_LOG.block(),
            BlockItemIds.ACACIA_WOOD.block(),
            BlockItemIds.STRIPPED_ACACIA_WOOD.block(),

            // DARK OAK
            BlockItemIds.DARK_OAK_LOG.block(),
            BlockItemIds.STRIPPED_DARK_OAK_LOG.block(),
            BlockItemIds.DARK_OAK_WOOD.block(),
            BlockItemIds.STRIPPED_DARK_OAK_WOOD.block(),

            // MANGROVE
            BlockItemIds.MANGROVE_LOG.block(),
            BlockItemIds.STRIPPED_MANGROVE_LOG.block(),
            BlockItemIds.MANGROVE_WOOD.block(),
            BlockItemIds.STRIPPED_MANGROVE_WOOD.block(),

            // CHERRY
            BlockItemIds.CHERRY_LOG.block(),
            BlockItemIds.STRIPPED_CHERRY_LOG.block(),
            BlockItemIds.CHERRY_WOOD.block(),
            BlockItemIds.STRIPPED_CHERRY_WOOD.block(),

            // PALE OAK
            BlockItemIds.PALE_OAK_LOG.block(),
            BlockItemIds.STRIPPED_PALE_OAK_LOG.block(),
            BlockItemIds.PALE_OAK_WOOD.block(),
            BlockItemIds.STRIPPED_PALE_OAK_WOOD.block(),

            // CRIMSON
            BlockItemIds.CRIMSON_STEM.block(),
            BlockItemIds.STRIPPED_CRIMSON_STEM.block(),
            BlockItemIds.CRIMSON_HYPHAE.block(),
            BlockItemIds.STRIPPED_CRIMSON_HYPHAE.block(),

            // WARPED
            BlockItemIds.WARPED_STEM.block(),
            BlockItemIds.STRIPPED_WARPED_STEM.block(),
            BlockItemIds.WARPED_HYPHAE.block(),
            BlockItemIds.STRIPPED_WARPED_HYPHAE.block(),

            // BAMBOO
            BlockItemIds.BAMBOO_BLOCK.block(),
            BlockItemIds.STRIPPED_BAMBOO_BLOCK.block()
    );

    public static final Set<ResourceKey<Block>> PROCESSED_WOOD = Set.of(
            BlockItemIds.OAK_BUTTON.block(),
            BlockItemIds.SPRUCE_BUTTON.block(),
            BlockItemIds.BIRCH_BUTTON.block(),
            BlockItemIds.JUNGLE_BUTTON.block(),
            BlockItemIds.ACACIA_BUTTON.block(),
            BlockItemIds.DARK_OAK_BUTTON.block(),
            BlockItemIds.MANGROVE_BUTTON.block(),
            BlockItemIds.CHERRY_BUTTON.block(),
            BlockItemIds.PALE_OAK_BUTTON.block(),
            BlockItemIds.CRIMSON_BUTTON.block(),
            BlockItemIds.WARPED_BUTTON.block(),
            BlockItemIds.BAMBOO_BUTTON.block(),

            // DOORS
            BlockItemIds.OAK_DOOR.block(),
            BlockItemIds.SPRUCE_DOOR.block(),
            BlockItemIds.BIRCH_DOOR.block(),
            BlockItemIds.JUNGLE_DOOR.block(),
            BlockItemIds.ACACIA_DOOR.block(),
            BlockItemIds.DARK_OAK_DOOR.block(),
            BlockItemIds.MANGROVE_DOOR.block(),
            BlockItemIds.CHERRY_DOOR.block(),
            BlockItemIds.PALE_OAK_DOOR.block(),
            BlockItemIds.CRIMSON_DOOR.block(),
            BlockItemIds.WARPED_DOOR.block(),
            BlockItemIds.BAMBOO_DOOR.block(),

            // FENCES
            BlockItemIds.OAK_FENCE.block(),
            BlockItemIds.SPRUCE_FENCE.block(),
            BlockItemIds.BIRCH_FENCE.block(),
            BlockItemIds.JUNGLE_FENCE.block(),
            BlockItemIds.ACACIA_FENCE.block(),
            BlockItemIds.DARK_OAK_FENCE.block(),
            BlockItemIds.MANGROVE_FENCE.block(),
            BlockItemIds.CHERRY_FENCE.block(),
            BlockItemIds.PALE_OAK_FENCE.block(),
            BlockItemIds.CRIMSON_FENCE.block(),
            BlockItemIds.WARPED_FENCE.block(),
            BlockItemIds.BAMBOO_FENCE.block(),

            // FENCE GATES
            BlockItemIds.OAK_FENCE_GATE.block(),
            BlockItemIds.SPRUCE_FENCE_GATE.block(),
            BlockItemIds.BIRCH_FENCE_GATE.block(),
            BlockItemIds.JUNGLE_FENCE_GATE.block(),
            BlockItemIds.ACACIA_FENCE_GATE.block(),
            BlockItemIds.DARK_OAK_FENCE_GATE.block(),
            BlockItemIds.MANGROVE_FENCE_GATE.block(),
            BlockItemIds.CHERRY_FENCE_GATE.block(),
            BlockItemIds.PALE_OAK_FENCE_GATE.block(),
            BlockItemIds.CRIMSON_FENCE_GATE.block(),
            BlockItemIds.WARPED_FENCE_GATE.block(),
            BlockItemIds.BAMBOO_FENCE_GATE.block(),

            // SIGNS
            BlockItemIds.OAK_SIGN.block(),
            BlockItemIds.SPRUCE_SIGN.block(),
            BlockItemIds.BIRCH_SIGN.block(),
            BlockItemIds.JUNGLE_SIGN.block(),
            BlockItemIds.ACACIA_SIGN.block(),
            BlockItemIds.DARK_OAK_SIGN.block(),
            BlockItemIds.MANGROVE_SIGN.block(),
            BlockItemIds.CHERRY_SIGN.block(),
            BlockItemIds.PALE_OAK_SIGN.block(),
            BlockItemIds.CRIMSON_SIGN.block(),
            BlockItemIds.WARPED_SIGN.block(),
            BlockItemIds.BAMBOO_SIGN.block(),

            // HANGING SIGNS
            BlockItemIds.OAK_HANGING_SIGN.block(),
            BlockItemIds.SPRUCE_HANGING_SIGN.block(),
            BlockItemIds.BIRCH_HANGING_SIGN.block(),
            BlockItemIds.JUNGLE_HANGING_SIGN.block(),
            BlockItemIds.ACACIA_HANGING_SIGN.block(),
            BlockItemIds.DARK_OAK_HANGING_SIGN.block(),
            BlockItemIds.MANGROVE_HANGING_SIGN.block(),
            BlockItemIds.CHERRY_HANGING_SIGN.block(),
            BlockItemIds.PALE_OAK_HANGING_SIGN.block(),
            BlockItemIds.CRIMSON_HANGING_SIGN.block(),
            BlockItemIds.WARPED_HANGING_SIGN.block(),
            BlockItemIds.BAMBOO_HANGING_SIGN.block(),

            // SHELVES
            BlockItemIds.OAK_SHELF.block(),
            BlockItemIds.SPRUCE_SHELF.block(),
            BlockItemIds.BIRCH_SHELF.block(),
            BlockItemIds.JUNGLE_SHELF.block(),
            BlockItemIds.ACACIA_SHELF.block(),
            BlockItemIds.DARK_OAK_SHELF.block(),
            BlockItemIds.MANGROVE_SHELF.block(),
            BlockItemIds.CHERRY_SHELF.block(),
            BlockItemIds.PALE_OAK_SHELF.block(),
            BlockItemIds.CRIMSON_SHELF.block(),
            BlockItemIds.WARPED_SHELF.block(),
            BlockItemIds.BAMBOO_SHELF.block(),

            // PLANKS
            BlockItemIds.OAK_PLANKS.block(),
            BlockItemIds.SPRUCE_PLANKS.block(),
            BlockItemIds.BIRCH_PLANKS.block(),
            BlockItemIds.JUNGLE_PLANKS.block(),
            BlockItemIds.ACACIA_PLANKS.block(),
            BlockItemIds.DARK_OAK_PLANKS.block(),
            BlockItemIds.MANGROVE_PLANKS.block(),
            BlockItemIds.CHERRY_PLANKS.block(),
            BlockItemIds.PALE_OAK_PLANKS.block(),
            BlockItemIds.CRIMSON_PLANKS.block(),
            BlockItemIds.WARPED_PLANKS.block(),
            BlockItemIds.BAMBOO_PLANKS.block(),
            BlockItemIds.BAMBOO_MOSAIC.block(),

            // PRESSURE PLATES
            BlockItemIds.OAK_PRESSURE_PLATE.block(),
            BlockItemIds.SPRUCE_PRESSURE_PLATE.block(),
            BlockItemIds.BIRCH_PRESSURE_PLATE.block(),
            BlockItemIds.JUNGLE_PRESSURE_PLATE.block(),
            BlockItemIds.ACACIA_PRESSURE_PLATE.block(),
            BlockItemIds.DARK_OAK_PRESSURE_PLATE.block(),
            BlockItemIds.MANGROVE_PRESSURE_PLATE.block(),
            BlockItemIds.CHERRY_PRESSURE_PLATE.block(),
            BlockItemIds.PALE_OAK_PRESSURE_PLATE.block(),
            BlockItemIds.CRIMSON_PRESSURE_PLATE.block(),
            BlockItemIds.WARPED_PRESSURE_PLATE.block(),
            BlockItemIds.BAMBOO_PRESSURE_PLATE.block(),

            // SLABS
            BlockItemIds.OAK_SLAB.block(),
            BlockItemIds.SPRUCE_SLAB.block(),
            BlockItemIds.BIRCH_SLAB.block(),
            BlockItemIds.JUNGLE_SLAB.block(),
            BlockItemIds.ACACIA_SLAB.block(),
            BlockItemIds.DARK_OAK_SLAB.block(),
            BlockItemIds.MANGROVE_SLAB.block(),
            BlockItemIds.CHERRY_SLAB.block(),
            BlockItemIds.PALE_OAK_SLAB.block(),
            BlockItemIds.CRIMSON_SLAB.block(),
            BlockItemIds.WARPED_SLAB.block(),
            BlockItemIds.BAMBOO_SLAB.block(),
            BlockItemIds.BAMBOO_MOSAIC_SLAB.block(),

            // STAIRS
            BlockItemIds.OAK_STAIRS.block(),
            BlockItemIds.SPRUCE_STAIRS.block(),
            BlockItemIds.BIRCH_STAIRS.block(),
            BlockItemIds.JUNGLE_STAIRS.block(),
            BlockItemIds.ACACIA_STAIRS.block(),
            BlockItemIds.DARK_OAK_STAIRS.block(),
            BlockItemIds.MANGROVE_STAIRS.block(),
            BlockItemIds.CHERRY_STAIRS.block(),
            BlockItemIds.PALE_OAK_STAIRS.block(),
            BlockItemIds.CRIMSON_STAIRS.block(),
            BlockItemIds.WARPED_STAIRS.block(),
            BlockItemIds.BAMBOO_STAIRS.block(),
            BlockItemIds.BAMBOO_MOSAIC_STAIRS.block(),

            // TRAPDOORS
            BlockItemIds.OAK_TRAPDOOR.block(),
            BlockItemIds.SPRUCE_TRAPDOOR.block(),
            BlockItemIds.BIRCH_TRAPDOOR.block(),
            BlockItemIds.JUNGLE_TRAPDOOR.block(),
            BlockItemIds.ACACIA_TRAPDOOR.block(),
            BlockItemIds.DARK_OAK_TRAPDOOR.block(),
            BlockItemIds.MANGROVE_TRAPDOOR.block(),
            BlockItemIds.CHERRY_TRAPDOOR.block(),
            BlockItemIds.PALE_OAK_TRAPDOOR.block(),
            BlockItemIds.CRIMSON_TRAPDOOR.block(),
            BlockItemIds.WARPED_TRAPDOOR.block(),
            BlockItemIds.BAMBOO_TRAPDOOR.block(),

            // TYPE 3
            BlockItemIds.CHISELED_BOOKSHELF.block(),
            BlockItemIds.BOOKSHELF.block(),
            BlockItemIds.CAMPFIRE.block(),
            BlockItemIds.SOUL_CAMPFIRE.block(),
            BlockItemIds.CHEST.block(),
            BlockItemIds.BARREL.block(),
            BlockItemIds.CRAFTING_TABLE.block(),
            BlockItemIds.CARTOGRAPHY_TABLE.block(),
            BlockItemIds.FLETCHING_TABLE.block(),
            BlockItemIds.SMITHING_TABLE.block(),
            BlockItemIds.COMPOSTER.block(),
            BlockItemIds.LADDER.block(),
            BlockItemIds.SCAFFOLDING.block(),
            BlockItemIds.LECTERN.block(),
            BlockItemIds.TRAPPED_CHEST.block(),
            BlockItemIds.BEE_NEST.block(),
            BlockItemIds.BEEHIVE.block(),
            BlockItemIds.JUKEBOX.block(),
            BlockItemIds.NOTE_BLOCK.block(),
            BlockItemIds.LOOM.block()
    );

    public static final Set<ResourceKey<Block>> FRAGILE_STONE_BLOCKS = Set.of(
            BlockItemIds.SANDSTONE.block(),
            BlockItemIds.RED_SANDSTONE.block(),
            BlockItemIds.TUFF.block(),
            BlockItemIds.CALCITE.block()
    );

    public static final Set<ResourceKey<Block>> STURDY_STONE_BLOCKS = Set.of(
            BlockItemIds.STONE.block(),
            MEOBlockItemIds.BREAKING_STONE.block(),
            BlockItemIds.COBBLESTONE.block(),
            BlockItemIds.GRANITE.block(),
            BlockItemIds.ANDESITE.block(),
            BlockItemIds.DIORITE.block(),
            BlockItemIds.DRIPSTONE_BLOCK.block(),
            BlockItemIds.POINTED_DRIPSTONE.block(),

            // STONE ORES
            BlockItemIds.COAL_ORE.block(),
            BlockItemIds.COPPER_ORE.block(),
            BlockItemIds.DIAMOND_ORE.block(),
            BlockItemIds.EMERALD_ORE.block(),
            BlockItemIds.GOLD_ORE.block(),
            BlockItemIds.IRON_ORE.block(),
            BlockItemIds.LAPIS_ORE.block(),
            BlockItemIds.REDSTONE_ORE.block(),

            // TOXIC BLOCKS
            BlockItemIds.SULFUR.block(),
            BlockItemIds.CINNABAR.block(),
            BlockItemIds.NETHERRACK.block(),
            BlockItemIds.BLACKSTONE.block(),
            BlockItemIds.BASALT.block()
    );

    public static final Set<ResourceKey<Block>> TOUGH_STONE_BLOCKS = Set.of(
            BlockItemIds.DEEPSLATE.block(),
            MEOBlockItemIds.BREAKING_DEEPSLATE.block(),
            BlockItemIds.COBBLED_DEEPSLATE.block(),
            BlockItemIds.OBSIDIAN.block(),
            BlockItemIds.CRYING_OBSIDIAN.block(),

            // DEEPSLATE ORES
            BlockItemIds.DEEPSLATE_COAL_ORE.block(),
            BlockItemIds.DEEPSLATE_COPPER_ORE.block(),
            BlockItemIds.DEEPSLATE_DIAMOND_ORE.block(),
            BlockItemIds.DEEPSLATE_EMERALD_ORE.block(),
            BlockItemIds.DEEPSLATE_GOLD_ORE.block(),
            BlockItemIds.DEEPSLATE_IRON_ORE.block(),
            BlockItemIds.DEEPSLATE_LAPIS_ORE.block(),
            BlockItemIds.DEEPSLATE_REDSTONE_ORE.block()
    );

    public static final Set<ResourceKey<Block>> DIRTY_BLOCKS = Set.of(
            BlockItemIds.DIRT.block(),
            BlockItemIds.COARSE_DIRT.block(),
            BlockItemIds.DIRT_PATH.block(),
            BlockItemIds.MYCELIUM.block(),
            BlockItemIds.PODZOL.block(),
            BlockItemIds.ROOTED_DIRT.block(),
            BlockItemIds.GRAVEL.block(),
            BlockItemIds.SUSPICIOUS_GRAVEL.block(),
            BlockItemIds.CLAY.block(),
            BlockItemIds.MUD.block(),
            BlockItemIds.SAND.block(),
            BlockItemIds.SUSPICIOUS_SAND.block(),
            BlockItemIds.RED_SAND.block(),
            BlockItemIds.SOUL_SAND.block(),
            BlockItemIds.SOUL_SOIL.block(),

            // FERTILE SOILS
            BlockItemIds.GRASS_BLOCK.block(),
            BlockItemIds.FARMLAND.block()
    );
}
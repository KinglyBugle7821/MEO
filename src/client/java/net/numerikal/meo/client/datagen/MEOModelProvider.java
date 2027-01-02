package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.numerikal.meo.data.MEOBlockStateProperties;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class MEOModelProvider extends FabricModelProvider {
    public MEOModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        MEOBlockStateModelGenerator.registerRoofFrameThatchModel(blockModelGenerators);
        MEOBlockStateModelGenerator.registerRoofFrameDaubModel(blockModelGenerators);
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.OAK_ROOF_FRAME, "oak");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.SPRUCE_ROOF_FRAME, "spruce");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.BIRCH_ROOF_FRAME, "birch");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.JUNGLE_ROOF_FRAME, "jungle");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.ACACIA_ROOF_FRAME, "acacia");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.DARK_OAK_ROOF_FRAME, "dark_oak");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.MANGROVE_ROOF_FRAME, "mangrove");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.CHERRY_ROOF_FRAME, "cherry");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.PALE_OAK_ROOF_FRAME, "pale_oak");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.CRIMSON_ROOF_FRAME, "crimson");
        MEOBlockStateModelGenerator.registerRoofFrame(blockModelGenerators, MEOBlocks.WARPED_ROOF_FRAME, "warped");

        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.OAK_WALL_FRAME, "oak");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.SPRUCE_WALL_FRAME, "spruce");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.BIRCH_WALL_FRAME, "birch");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.JUNGLE_WALL_FRAME, "jungle");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.ACACIA_WALL_FRAME, "acacia");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.DARK_OAK_WALL_FRAME, "dark_oak");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.MANGROVE_WALL_FRAME, "mangrove");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.CHERRY_WALL_FRAME, "cherry");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.PALE_OAK_WALL_FRAME, "pale_oak");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.CRIMSON_WALL_FRAME, "crimson");
        MEOBlockStateModelGenerator.registerWallFrame(blockModelGenerators, MEOBlocks.WARPED_WALL_FRAME, "warped");

        blockModelGenerators.createTrivialCube(MEOBlocks.LOOSE_DIRT);

        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.OAK_STUMP, Blocks.OAK_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.SPRUCE_STUMP, Blocks.SPRUCE_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.BIRCH_STUMP, Blocks.BIRCH_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.JUNGLE_STUMP, Blocks.JUNGLE_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.ACACIA_STUMP, Blocks.ACACIA_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.DARK_OAK_STUMP, Blocks.DARK_OAK_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.MANGROVE_STUMP, Blocks.MANGROVE_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.CHERRY_STUMP, Blocks.CHERRY_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.PALE_OAK_STUMP, Blocks.PALE_OAK_LOG);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.WARPED_STUMP, Blocks.WARPED_STEM);
        MEOBlockStateModelGenerator.registerStump(blockModelGenerators, MEOBlocks.CRIMSON_STUMP, Blocks.CRIMSON_STEM);

        blockModelGenerators.createCropBlock(MEOBlocks.WILD_POTATO, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_CARROT, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_OAT, BlockStateProperties.AGE_7, 0, 1, 2, 3, 4, 5, 6, 7);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_LENTIL, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_TOMATO, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_CABBAGE, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_ONION, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.WILD_GINGER, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.OAT, BlockStateProperties.AGE_7, 0, 1, 2, 3, 4, 5, 6, 7);
        blockModelGenerators.createCropBlock(MEOBlocks.LENTIL, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.TOMATO, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.CABBAGE, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.ONION, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        blockModelGenerators.createCropBlock(MEOBlocks.GINGER, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);

        blockModelGenerators.createCrossBlock(MEOBlocks.YARROW, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlock(MEOBlocks.CHAMOMILE, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlock(MEOBlocks.MINT, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlock(MEOBlocks.SAGE, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.createDoublePlant(MEOBlocks.TALL_REED, BlockModelGenerators.PlantType.NOT_TINTED);
        blockModelGenerators.createCrossBlock(MEOBlocks.REED, BlockModelGenerators.PlantType.NOT_TINTED);

        MEOBlockStateModelGenerator.registerBreakingStone(
                blockModelGenerators,
                MEOBlocks.BREAKING_STONE
        );

        MEOBlockStateModelGenerator.registerBreakingStone(
                blockModelGenerators,
                MEOBlocks.BREAKING_DEEPSLATE
        );

        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_OAK_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_OAK_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_SPRUCE_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_SPRUCE_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_BIRCH_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_BIRCH_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_JUNGLE_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_JUNGLE_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_ACACIA_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_ACACIA_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_DARK_OAK_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_DARK_OAK_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_MANGROVE_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_MANGROVE_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_CHERRY_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_CHERRY_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_PALE_OAK_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_PALE_OAK_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_CRIMSON_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_CRIMSON_STEM)
        );
        MEOBlockStateModelGenerator.registerBreakingStump(
                blockModelGenerators,
                MEOBlocks.BREAKING_WARPED_STUMP,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_WARPED_STEM)
        );

        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_OAK_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_OAK_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_SPRUCE_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_SPRUCE_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_BIRCH_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_BIRCH_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_JUNGLE_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_JUNGLE_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_ACACIA_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_ACACIA_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_DARK_OAK_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_DARK_OAK_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_MANGROVE_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_MANGROVE_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_CHERRY_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_CHERRY_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_PALE_OAK_LOG,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_PALE_OAK_LOG)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_WARPED_STEM,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_WARPED_STEM)
        );
        MEOBlockStateModelGenerator.registerBreakingLog(
                blockModelGenerators,
                MEOBlocks.BREAKING_CRIMSON_STEM,
                MEOBlockStateModelGenerator.blockAndTopForEnds(Blocks.STRIPPED_CRIMSON_STEM)
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(MEOItems.FUR_CLOAK, ModelTemplates.FLAT_ITEM);

        MEOItems.ROUGH_WOOL.forEach(item -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM));
        MEOItems.YARN.forEach(item -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM));
        MEOItems.WOVEN_CLOTH.forEach(item -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM));

        itemModelGenerators.generateFlatItem(MEOItems.OAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.LENTILS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.TOMATO, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CABBAGE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.SUNFLOWER_SEEDS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.FLOUR, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DOUGH, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.COMPOST, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.WOODEN_MESH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FRAME_LOOM, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.DRIED_BEEF, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIED_PORKCHOP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIED_CHICKEN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIED_COD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIED_MUTTON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIED_RABBIT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_BEEF, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_PORKCHOP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_CHICKEN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_COD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_MUTTON, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SMOKED_RABBIT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.TABLE_SALT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.ROUGH_SALT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.ASH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.TALLOW, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.WOODEN_STAKE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.WATER_POUCH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BANDAGE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BANDAGE_WITH_HERBAL_POULTICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.WOODEN_SPLINT, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.FLINT_FLAKE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_SCRAPER, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.PEBBLE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.ROCK, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.FLINT_HATCHET_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_PICK_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_SPADE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_HOE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_KNIFE_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_SPEAR_HEAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_ARROWHEAD, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.FLINT_HATCHET, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_PICK, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_SPADE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.FLINT_KNIFE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateSpear(MEOItems.FLINT_SPEAR);

        itemModelGenerators.generateFlatItem(MEOItems.DRIED_GRASS_SHEAF, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.TWINE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.REED_BUNDLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.REED.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.TALL_REED.asItem(), ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOBlocks.YARROW.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.CHAMOMILE.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.MINT.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.SAGE.asItem(), ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.DRIED_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.LEATHER_STRIP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.CLAY_CLUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DIRT_CLUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.GRAVEL_CLUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.MUD_CLUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SAND_CLUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.RED_SAND_CLUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SOUL_CLUMP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.GRANITE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.ANDESITE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DIORITE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DRIPSTONE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SULFUR_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CINNABAR_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.OBSIDIAN_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.TUFF_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CALCITE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SANDSTONE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.RED_SANDSTONE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.NETHERRACK_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BLACKSTONE_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BASALT_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.END_STONE_CHUNK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.OAK_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SPRUCE_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BIRCH_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.JUNGLE_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.ACACIA_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DARK_OAK_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.MANGROVE_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CHERRY_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.PALE_OAK_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CRIMSON_BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.WARPED_BARK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.OAK_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SPRUCE_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BIRCH_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.JUNGLE_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.ACACIA_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DARK_OAK_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.MANGROVE_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CHERRY_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.PALE_OAK_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CRIMSON_WOOD_CHIP, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.WARPED_WOOD_CHIP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.OAK_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.SPRUCE_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BIRCH_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.JUNGLE_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.ACACIA_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.DARK_OAK_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.MANGROVE_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CHERRY_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.PALE_OAK_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.CRIMSON_PLANK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.WARPED_PLANK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.STEEL_INGOT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.STEEL_HELMET, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_CHESTPLATE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_LEGGINGS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_BOOTS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.STEEL_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateSpear(MEOItems.STEEL_SPEAR);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.STEEL_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);

    }

    @Override
    public String getName() {
        return "MEOModelProvider";
    }
}

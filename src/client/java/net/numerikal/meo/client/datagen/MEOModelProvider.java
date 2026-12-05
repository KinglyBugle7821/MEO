package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelDispatcher;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.numerikal.meo.MEO;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

public class MEOModelProvider extends FabricModelProvider {
    public MEOModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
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
        itemModelGenerators.generateFlatItem(MEOItems.WATER_POUCH, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.BANDAGE, ModelTemplates.FLAT_ITEM);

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

        itemModelGenerators.generateFlatItem(MEOItems.WOOD_CHIP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.DRIED_GRASS_SHEAF, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.TWINE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.REED_BUNDLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.REED.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOBlocks.TALL_REED.asItem(), ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.DRIED_LEATHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MEOItems.LEATHER_STRIP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(MEOItems.CLAY_LUMP, ModelTemplates.FLAT_ITEM);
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

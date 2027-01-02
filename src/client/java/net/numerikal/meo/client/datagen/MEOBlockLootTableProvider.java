package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.*;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.core.component.predicates.EnchantmentsPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.numerikal.meo.block.*;
import net.numerikal.meo.data.MEOBlockStateProperties;
import net.numerikal.meo.block.property.Parts;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MEOBlockLootTableProvider extends FabricBlockLootSubProvider {
    protected MEOBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }
    HolderGetter<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

    @Override
    public void generate() {
        add(MEOBlocks.SALT_CRUST, createClumpDrop(MEOBlocks.SALT_CRUST, MEOItems.ROUGH_SALT, 1, 3));

        dropSelf(MEOBlocks.COMPOST_BIN);
        dropSelf(MEOBlocks.WOODEN_BUCKET);
        dropSelf(MEOBlocks.WOVEN_BASKET);
        dropSelf(MEOBlocks.STONE_BEDDING);

        dropSelf(MEOBlocks.UNFIRED_CLAY_COOKING_POT);
        dropSelf(MEOBlocks.UNFIRED_CLAY_JUG);
        dropSelf(MEOBlocks.UNFIRED_CLAY_BOWL);
        dropSelf(MEOBlocks.UNFIRED_CLAY_POTTERY_LID);

        dropSelf(MEOBlocks.DRIED_CLAY_COOKING_POT);
        dropSelf(MEOBlocks.DRIED_CLAY_JUG);
        dropSelf(MEOBlocks.DRIED_CLAY_BOWL);
        dropSelf(MEOBlocks.DRIED_CLAY_POTTERY_LID);

        dropSelf(MEOBlocks.CLAY_COOKING_POT);
        dropSelf(MEOBlocks.CLAY_JUG);
        dropSelf(MEOBlocks.CLAY_BOWL);
        dropSelf(MEOBlocks.CLAY_POTTERY_LID);

        add(MEOBlocks.THATCH, createThatchDrop());
        dropSelf(MEOBlocks.ROPE);

        dropSelf(MEOBlocks.DRYING_TRAY);
        add(MEOBlocks.CAMPFIRE, createCampfireDrop());
        add(MEOBlocks.THATCH_BEDROLL, createSinglePropConditionTable(MEOBlocks.THATCH_BEDROLL, ThatchBedrollBlock.PART, BedPart.HEAD));
        add(MEOBlocks.WILD_POTATO, createWildCropBlockDrop(MEOBlocks.WILD_POTATO, WildPotatoBlock.AGE, Items.POTATO));
        add(MEOBlocks.WILD_CARROT, createWildCropBlockDrop(MEOBlocks.WILD_CARROT, WildCarrotBlock.AGE, Items.CARROT));
        add(MEOBlocks.WILD_OAT, createWildCropDrops(MEOBlocks.WILD_OAT, MEOItems.OAT, MEOItems.OAT_SEEDS, WildCropBlock.AGE));
        add(MEOBlocks.WILD_LENTIL, createWildCropDrops(MEOBlocks.WILD_LENTIL, MEOItems.LENTILS, MEOItems.LENTIL_SEEDS, WildCropBlock.AGE));
        add(MEOBlocks.WILD_TOMATO, createWildCropBlockDrop(MEOBlocks.WILD_TOMATO, BlockStateProperties.AGE_7, MEOItems.TOMATO));
        add(MEOBlocks.WILD_CABBAGE, createWildCropBlockDrop(MEOBlocks.WILD_CABBAGE, BlockStateProperties.AGE_7, MEOItems.CABBAGE));
        add(MEOBlocks.WILD_ONION, createWildCropBlockDrop(MEOBlocks.WILD_ONION, BlockStateProperties.AGE_7, MEOBlocks.ONION.asItem()));
        add(MEOBlocks.WILD_GINGER, createWildCropBlockDrop(MEOBlocks.WILD_GINGER, BlockStateProperties.AGE_7, MEOBlocks.GINGER.asItem()));
        LootItemBlockStatePropertyCondition.Builder isOatMaxAge = LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.OAT).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7));
        add(MEOBlocks.OAT, createCropDrops(MEOBlocks.OAT, MEOItems.OAT, MEOItems.OAT_SEEDS, isOatMaxAge));
        LootItemBlockStatePropertyCondition.Builder areLentilsMaxAge = LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.LENTIL).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7));
        add(MEOBlocks.LENTIL, createCropDrops(MEOBlocks.LENTIL, MEOItems.LENTILS, MEOItems.LENTIL_SEEDS, areLentilsMaxAge));
        add(MEOBlocks.TOMATO, createSingleItemCropDrop(MEOBlocks.TOMATO, MEOItems.TOMATO, BlockStateProperties.AGE_7));
        add(MEOBlocks.CABBAGE, createSingleItemCropDrop(MEOBlocks.CABBAGE, MEOItems.CABBAGE, BlockStateProperties.AGE_7));
        add(MEOBlocks.ONION, createSingleItemCropDrop(MEOBlocks.ONION, MEOBlocks.ONION.asItem(), BlockStateProperties.AGE_7));
        add(MEOBlocks.GINGER, createSingleItemCropDrop(MEOBlocks.GINGER, MEOBlocks.GINGER.asItem(), BlockStateProperties.AGE_7));
        add(MEOBlocks.CARPENTER_BENCH_BASE, createSinglePropConditionTable(MEOBlocks.CARPENTER_BENCH_BASE, MEOBlockStateProperties.PARTS, Parts.LEFT));
        add(MEOBlocks.CARPENTER_BENCH, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(MEOBlocks.CARPENTER_BENCH_BASE.asItem()))
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.CARPENTER_BENCH)
                                .setProperties(StatePropertiesPredicate.Builder.properties()
                                        .hasProperty(MEOBlockStateProperties.PARTS, Parts.LEFT)))));

        dropSelf(MEOBlocks.LOOSE_STONE);
        dropSelf(MEOBlocks.FLINT_NODULE);
        dropSelf(MEOBlocks.FALLEN_BRANCH);

        add(MEOBlocks.REED, createFibrousBlockDrop(MEOBlocks.REED, MEOItems.REED_BUNDLE));
        add(MEOBlocks.TALL_REED, createFibrousBlockDrop(MEOBlocks.TALL_REED, MEOItems.REED_BUNDLE));

        add(MEOBlocks.LOOSE_DIRT, createClumpDrop(MEOBlocks.LOOSE_DIRT, MEOBlocks.LOOSE_DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.DIRT, createClumpDrop(Blocks.DIRT, Blocks.DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.COARSE_DIRT, createClumpDrop(Blocks.COARSE_DIRT, Blocks.COARSE_DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.DIRT_PATH, createClumpDrop(Blocks.DIRT_PATH, Blocks.DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.GRASS_BLOCK, createClumpDrop(Blocks.GRASS_BLOCK, Blocks.DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.MYCELIUM, createClumpDrop(Blocks.MYCELIUM, Blocks.DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.PODZOL, createClumpDrop(Blocks.PODZOL, Blocks.DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.ROOTED_DIRT, createClumpDrop(Blocks.ROOTED_DIRT, Blocks.ROOTED_DIRT.asItem(), MEOItems.DIRT_CLUMP, 1f, 4f, ItemTags.SHOVELS));

        add(Blocks.STONE, createClumpDrop(Blocks.STONE, Blocks.COBBLESTONE.asItem(), MEOItems.ROCK, 1f, 1f, MEOTags.Items.DIAMOND_LEVEL_PICKAXE));
        add(Blocks.COBBLESTONE, createClumpDrop(Blocks.COBBLESTONE, Blocks.COBBLESTONE.asItem(), MEOItems.PEBBLE, 1f, 1f, MEOTags.Items.DIAMOND_LEVEL_PICKAXE));

        add(Blocks.DEEPSLATE, createClumpDrop(Blocks.DEEPSLATE, Blocks.COBBLED_DEEPSLATE.asItem(), MEOItems.ROCK, 1f, 1f, MEOTags.Items.DIAMOND_LEVEL_PICKAXE));
        add(Blocks.COBBLED_DEEPSLATE, createClumpDrop(Blocks.COBBLED_DEEPSLATE, Blocks.COBBLED_DEEPSLATE.asItem(), MEOItems.ROCK, 1f, 1f, MEOTags.Items.DIAMOND_LEVEL_PICKAXE));

        add(Blocks.GRANITE, createClumpDrop(Blocks.GRANITE, MEOItems.GRANITE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.ANDESITE, createClumpDrop(Blocks.ANDESITE, MEOItems.ANDESITE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.DIORITE, createClumpDrop(Blocks.DIORITE, MEOItems.DIORITE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.DRIPSTONE_BLOCK, createClumpDrop(Blocks.DRIPSTONE_BLOCK, MEOItems.DRIPSTONE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.POINTED_DRIPSTONE, createClumpDrop(Blocks.POINTED_DRIPSTONE, MEOItems.DRIPSTONE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.SULFUR, createClumpDrop(Blocks.SULFUR, MEOItems.SULFUR_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.POTENT_SULFUR, createClumpDrop(Blocks.POTENT_SULFUR, MEOItems.SULFUR_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.CINNABAR, createClumpDrop(Blocks.CINNABAR, MEOItems.CINNABAR_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.OBSIDIAN, createClumpDrop(Blocks.OBSIDIAN, MEOItems.OBSIDIAN_SHARD, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.CRYING_OBSIDIAN, createClumpDrop(Blocks.CRYING_OBSIDIAN, MEOItems.OBSIDIAN_SHARD, 1f, 2f, ItemTags.PICKAXES));
        add(Blocks.TUFF, createClumpDrop(Blocks.TUFF, MEOItems.TUFF_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.CALCITE, createClumpDrop(Blocks.CALCITE, MEOItems.CALCITE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.SANDSTONE, createClumpDrop(Blocks.SANDSTONE, MEOItems.SANDSTONE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.RED_SANDSTONE, createClumpDrop(Blocks.RED_SANDSTONE, MEOItems.RED_SANDSTONE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.NETHERRACK, createClumpDrop(Blocks.NETHERRACK, MEOItems.NETHERRACK_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.BLACKSTONE, createClumpDrop(Blocks.BLACKSTONE, MEOItems.BLACKSTONE_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.BASALT, createClumpDrop(Blocks.BASALT, MEOItems.BASALT_CHUNK, 1f, 4f, ItemTags.PICKAXES));
        add(Blocks.SMOOTH_BASALT, createClumpDrop(Blocks.SMOOTH_BASALT, MEOItems.BASALT_CHUNK, 1f, 4f, ItemTags.PICKAXES));

        add(Blocks.GRAVEL, createClumpDrop(Blocks.GRAVEL, Blocks.GRAVEL.asItem(), MEOItems.GRAVEL_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.MUD, createClumpDrop(Blocks.MUD, Blocks.MUD.asItem(), MEOItems.MUD_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.SAND, createClumpDrop(Blocks.SAND, Blocks.SAND.asItem(), MEOItems.SAND_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.RED_SAND, createClumpDrop(Blocks.RED_SAND, Blocks.RED_SAND.asItem(), MEOItems.RED_SAND_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.SOUL_SAND, createClumpDrop(Blocks.SOUL_SAND, Blocks.SOUL_SAND.asItem(), MEOItems.SOUL_CLUMP, 1f, 4f, ItemTags.SHOVELS));
        add(Blocks.SOUL_SOIL, createClumpDrop(Blocks.SOUL_SOIL, Blocks.SOUL_SOIL.asItem(), MEOItems.SOUL_CLUMP, 1f, 4f, ItemTags.SHOVELS));

        add(Blocks.STRIPPED_OAK_LOG, createClumpDrop(Blocks.STRIPPED_OAK_LOG, Blocks.STRIPPED_OAK_LOG.asItem(), MEOItems.OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.OAK_WOOD, createClumpDrop(Blocks.OAK_WOOD, Blocks.OAK_WOOD.asItem(), MEOItems.OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_OAK_WOOD, createClumpDrop(Blocks.STRIPPED_OAK_WOOD, Blocks.STRIPPED_OAK_WOOD.asItem(), MEOItems.OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_SPRUCE_LOG, createClumpDrop(Blocks.STRIPPED_SPRUCE_LOG, Blocks.STRIPPED_SPRUCE_LOG.asItem(), MEOItems.SPRUCE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.SPRUCE_WOOD, createClumpDrop(Blocks.SPRUCE_WOOD, Blocks.SPRUCE_WOOD.asItem(), MEOItems.SPRUCE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_SPRUCE_WOOD, createClumpDrop(Blocks.STRIPPED_SPRUCE_WOOD, Blocks.STRIPPED_SPRUCE_WOOD.asItem(), MEOItems.SPRUCE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_BIRCH_LOG, createClumpDrop(Blocks.STRIPPED_BIRCH_LOG, Blocks.STRIPPED_BIRCH_LOG.asItem(), MEOItems.BIRCH_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.BIRCH_WOOD, createClumpDrop(Blocks.BIRCH_WOOD, Blocks.BIRCH_WOOD.asItem(), MEOItems.BIRCH_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_BIRCH_WOOD, createClumpDrop(Blocks.STRIPPED_BIRCH_WOOD, Blocks.STRIPPED_BIRCH_WOOD.asItem(), MEOItems.BIRCH_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_JUNGLE_LOG, createClumpDrop(Blocks.STRIPPED_JUNGLE_LOG, Blocks.STRIPPED_JUNGLE_LOG.asItem(), MEOItems.JUNGLE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.JUNGLE_WOOD, createClumpDrop(Blocks.JUNGLE_WOOD, Blocks.JUNGLE_WOOD.asItem(), MEOItems.JUNGLE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_JUNGLE_WOOD, createClumpDrop(Blocks.STRIPPED_JUNGLE_WOOD, Blocks.STRIPPED_JUNGLE_WOOD.asItem(), MEOItems.JUNGLE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_ACACIA_LOG, createClumpDrop(Blocks.STRIPPED_ACACIA_LOG, Blocks.STRIPPED_ACACIA_LOG.asItem(), MEOItems.ACACIA_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.ACACIA_WOOD, createClumpDrop(Blocks.ACACIA_WOOD, Blocks.ACACIA_WOOD.asItem(), MEOItems.ACACIA_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_ACACIA_WOOD, createClumpDrop(Blocks.STRIPPED_ACACIA_WOOD, Blocks.STRIPPED_ACACIA_WOOD.asItem(), MEOItems.ACACIA_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_DARK_OAK_LOG, createClumpDrop(Blocks.STRIPPED_DARK_OAK_LOG, Blocks.STRIPPED_DARK_OAK_LOG.asItem(), MEOItems.DARK_OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.DARK_OAK_WOOD, createClumpDrop(Blocks.DARK_OAK_WOOD, Blocks.DARK_OAK_WOOD.asItem(), MEOItems.DARK_OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_DARK_OAK_WOOD, createClumpDrop(Blocks.STRIPPED_DARK_OAK_WOOD, Blocks.STRIPPED_DARK_OAK_WOOD.asItem(), MEOItems.DARK_OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_MANGROVE_LOG, createClumpDrop(Blocks.STRIPPED_MANGROVE_LOG, Blocks.STRIPPED_MANGROVE_LOG.asItem(), MEOItems.MANGROVE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.MANGROVE_WOOD, createClumpDrop(Blocks.MANGROVE_WOOD, Blocks.MANGROVE_WOOD.asItem(), MEOItems.MANGROVE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_MANGROVE_WOOD, createClumpDrop(Blocks.STRIPPED_MANGROVE_WOOD, Blocks.STRIPPED_MANGROVE_WOOD.asItem(), MEOItems.MANGROVE_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_CHERRY_LOG, createClumpDrop(Blocks.STRIPPED_CHERRY_LOG, Blocks.STRIPPED_CHERRY_LOG.asItem(), MEOItems.CHERRY_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.CHERRY_WOOD, createClumpDrop(Blocks.CHERRY_WOOD, Blocks.CHERRY_WOOD.asItem(), MEOItems.CHERRY_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_CHERRY_WOOD, createClumpDrop(Blocks.STRIPPED_CHERRY_WOOD, Blocks.STRIPPED_CHERRY_WOOD.asItem(), MEOItems.CHERRY_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_PALE_OAK_LOG, createClumpDrop(Blocks.STRIPPED_PALE_OAK_LOG, Blocks.STRIPPED_PALE_OAK_LOG.asItem(), MEOItems.PALE_OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.PALE_OAK_WOOD, createClumpDrop(Blocks.PALE_OAK_WOOD, Blocks.PALE_OAK_WOOD.asItem(), MEOItems.PALE_OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_PALE_OAK_WOOD, createClumpDrop(Blocks.STRIPPED_PALE_OAK_WOOD, Blocks.STRIPPED_PALE_OAK_WOOD.asItem(), MEOItems.PALE_OAK_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_CRIMSON_STEM, createClumpDrop(Blocks.STRIPPED_CRIMSON_STEM, Blocks.STRIPPED_CRIMSON_STEM.asItem(), MEOItems.CRIMSON_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.CRIMSON_HYPHAE, createClumpDrop(Blocks.CRIMSON_HYPHAE, Blocks.CRIMSON_HYPHAE.asItem(), MEOItems.CRIMSON_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_CRIMSON_HYPHAE, createClumpDrop(Blocks.STRIPPED_CRIMSON_HYPHAE, Blocks.STRIPPED_CRIMSON_HYPHAE.asItem(), MEOItems.CRIMSON_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(Blocks.STRIPPED_WARPED_STEM, createClumpDrop(Blocks.STRIPPED_WARPED_STEM, Blocks.STRIPPED_WARPED_STEM.asItem(), MEOItems.WARPED_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.WARPED_HYPHAE, createClumpDrop(Blocks.WARPED_HYPHAE, Blocks.WARPED_HYPHAE.asItem(), MEOItems.WARPED_WOOD_CHIP, 1f, 4f, ItemTags.AXES));
        add(Blocks.STRIPPED_WARPED_HYPHAE, createClumpDrop(Blocks.STRIPPED_WARPED_HYPHAE, Blocks.STRIPPED_WARPED_HYPHAE.asItem(), MEOItems.WARPED_WOOD_CHIP, 1f, 4f, ItemTags.AXES));

        add(MEOBlocks.GRASS_SHEAF, createGrassSheafDrop());
        add(MEOBlocks.CHARCOAL_PILE, createCharcoalPileDrop());

        Block[] grasses = {Blocks.SHORT_GRASS, Blocks.TALL_GRASS, Blocks.FERN, Blocks.LARGE_FERN, Blocks.BUSH};
        for (Block grass : grasses) {
            add(grass, block -> this.createGrassDrops(block)
                    .withPool(LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1))
                            .add(LootItem.lootTableItem(MEOBlocks.GRASS_SHEAF)
                                    .when(MatchTool.toolMatches(
                                            ItemPredicate.Builder.item()
                                                    .of(itemLookup, MEOItems.FLINT_FLAKE)
                                    ))
                            ).add(LootItem.lootTableItem(MEOItems.OAT_SEEDS)
                                    .when(LootItemRandomChanceCondition.randomChance(0.125f)))
                    )
            );
        }
    }

    private LootTable.Builder createCharcoalPileDrop() {
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(10f, 15f))
                                .add(
                                        AlternativesEntry.alternatives(
                                                LootItem.lootTableItem(Items.CHARCOAL)
                                                        .when(
                                                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.CHARCOAL_PILE)
                                                                        .setProperties(
                                                                                StatePropertiesPredicate.Builder.properties()
                                                                                        .hasProperty(MEOBlockStateProperties.READY, true)
                                                                        )
                                                        ),
                                                LootItem.lootTableItem(Items.STICK)
                                        )
                                )
                );
    }

    private LootTable.Builder createGrassSheafDrop() {
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(
                                        AlternativesEntry.alternatives(
                                                LootItem.lootTableItem(MEOItems.DRIED_GRASS_SHEAF)
                                                        .when(
                                                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.GRASS_SHEAF)
                                                                        .setProperties(
                                                                                StatePropertiesPredicate.Builder.properties()
                                                                                        .hasProperty(GrassSheafBlock.IS_DRY, true)
                                                                        )
                                                        ),
                                                LootItem.lootTableItem(MEOBlocks.GRASS_SHEAF)
                                        )
                                )
                );
    }
    private LootTable.Builder createCampfireDrop(){
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1))
                                .add(
                                        AlternativesEntry.alternatives(
                                                LootItem.lootTableItem(MEOItems.ASH)
                                                        .when(
                                                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.CAMPFIRE)
                                                                        .setProperties(
                                                                                StatePropertiesPredicate.Builder.properties()
                                                                                        .hasProperty(CampfireBlock.BURNT, true)
                                                                        )
                                                        )
                                        )
                                )
                );
    }

    private LootTable.Builder createThatchDrop() {
        LootPool.Builder pool = LootPool.lootPool().setRolls(ConstantValue.exactly(1));
        for (int stage = 1; stage <= 8; stage++) {
            pool.add(LootItem.lootTableItem(MEOItems.DRIED_GRASS_SHEAF)
                    .setWeight(1)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(stage)))
                    .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(MEOBlocks.THATCH)
                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                    .hasProperty(ThatchBlock.STAGE, stage))));
        }
        return LootTable.lootTable().withPool(pool);
    }

    private LootTable.Builder createWildCropBlockDrop(Block cropBlock, IntegerProperty ageProperty, Item drop) {
        LootItemCondition.Builder isWildCropMaxAge = LootItemBlockStatePropertyCondition.hasBlockStateProperties(cropBlock)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ageProperty, 7));
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);

        return applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool().add(LootItem.lootTableItem(drop)))
                        .withPool(
                                LootPool.lootPool()
                                        .when(isWildCropMaxAge)
                                        .add(
                                                LootItem.lootTableItem(drop)
                                                        .apply(ApplyBonusCount.addBonusBinomialDistributionCount(enchantments.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3))
                                        )
                        )
        );
    }
    public LootTable.Builder createWildCropDrops(Block original, Item cropDrop, Item seedDrop, IntegerProperty ageProperty) {
        LootItemCondition.Builder isWildCropMaxAge = LootItemBlockStatePropertyCondition.hasBlockStateProperties(original)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ageProperty, 7));
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.applyExplosionDecay(
                original,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add((LootItem.lootTableItem(cropDrop)
                                        .when(isWildCropMaxAge))
                                        .otherwise(LootItem.lootTableItem(seedDrop))))
                        .withPool(LootPool.lootPool()
                                .when(isWildCropMaxAge)
                                .add(LootItem.lootTableItem(seedDrop)
                                        .apply(ApplyBonusCount.addBonusBinomialDistributionCount(
                                                enchantments.getOrThrow(Enchantments.FORTUNE), 0.5714286f, 3)))));
    }
    private LootTable.Builder createSingleItemCropDrop(Block original, Item cropDrop, IntegerProperty ageProperty){
        LootItemCondition.Builder isCropMaxAge = LootItemBlockStatePropertyCondition.hasBlockStateProperties(original)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ageProperty, 7));
        HolderLookup.RegistryLookup<Enchantment> enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.applyExplosionDecay(
                original,
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool().add(
                                        LootItem.lootTableItem(
                                                cropDrop)))
                        .withPool(LootPool.lootPool()
                                .when(isCropMaxAge).add((
                                        LootItem.lootTableItem(cropDrop)
                                                .apply(ApplyBonusCount.addBonusBinomialDistributionCount(enchantments.getOrThrow(Enchantments.FORTUNE), 0.5714286f, 3)))))
        );
    }

    private LootTable.Builder createFibrousBlockDrop(Block fibrousBlock, Item drop){
        HolderGetter<Enchantment> enchantmentLookup =
                registries.lookupOrThrow(Registries.ENCHANTMENT);

        DataComponentMatchers silkTouchMatcher = DataComponentMatchers.Builder.components()
                .partial(
                        DataComponentPredicates.ENCHANTMENTS,
                        EnchantmentsPredicate.enchantments(
                                List.of(
                                        new EnchantmentPredicate(
                                                enchantmentLookup.getOrThrow(Enchantments.SILK_TOUCH),
                                                MinMaxBounds.Ints.atLeast(1)
                                        )
                                )
                        )
                )
                .build();

        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(AlternativesEntry.alternatives(

                                LootItem.lootTableItem(fibrousBlock)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .withComponents(silkTouchMatcher)
                                        )),

                                LootItem.lootTableItem(fibrousBlock)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .of(itemLookup, Items.SHEARS)
                                        )),

                                LootItem.lootTableItem(drop)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .of(itemLookup, MEOItems.FLINT_FLAKE)
                                        ))
                        ))
                );
    }

    private LootTable.Builder createClumpDrop(Block silkTouchBlock, Item toolBlock, Item dropItem, float min, float max, TagKey<Item> toolTag) {
        HolderGetter<Enchantment> enchantmentLookup =
                registries.lookupOrThrow(Registries.ENCHANTMENT);

        DataComponentMatchers silkTouchMatcher = DataComponentMatchers.Builder.components()
                .partial(
                        DataComponentPredicates.ENCHANTMENTS,
                        EnchantmentsPredicate.enchantments(
                                List.of(
                                        new EnchantmentPredicate(
                                                enchantmentLookup.getOrThrow(Enchantments.SILK_TOUCH),
                                                MinMaxBounds.Ints.atLeast(1)
                                        )
                                )
                        )
                )
                .build();

        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(AlternativesEntry.alternatives(

                                LootItem.lootTableItem(silkTouchBlock)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .withComponents(silkTouchMatcher)
                                        )),

                                LootItem.lootTableItem(toolBlock)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .of(itemLookup, toolTag)
                                        )),

                                LootItem.lootTableItem(dropItem)
                                        .apply(SetItemCountFunction.setCount(
                                                UniformGenerator.between(min, max)
                                        ))
                                        .apply(ApplyExplosionDecay.explosionDecay())
                        ))
                );
    }
    private LootTable.Builder createClumpDrop(Block silkTouchBlock, Item dropItem, float min, float max, TagKey<Item> toolTag) {
        HolderGetter<Enchantment> enchantmentLookup =
                registries.lookupOrThrow(Registries.ENCHANTMENT);

        DataComponentMatchers silkTouchMatcher = DataComponentMatchers.Builder.components()
                .partial(
                        DataComponentPredicates.ENCHANTMENTS,
                        EnchantmentsPredicate.enchantments(
                                List.of(
                                        new EnchantmentPredicate(
                                                enchantmentLookup.getOrThrow(Enchantments.SILK_TOUCH),
                                                MinMaxBounds.Ints.atLeast(1)
                                        )
                                )
                        )
                )
                .build();

        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(AlternativesEntry.alternatives(

                                LootItem.lootTableItem(silkTouchBlock)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .withComponents(silkTouchMatcher)
                                        )),

                                LootItem.lootTableItem(dropItem)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .of(itemLookup, toolTag)
                                        ))
                                        .apply(SetItemCountFunction.setCount(
                                                UniformGenerator.between(min, max)
                                        ))
                                        .apply(ApplyExplosionDecay.explosionDecay())
                        ))
                );
    }
    private LootTable.Builder createClumpDrop(Block silkTouchBlock, Item dropItem, float min, float max) {
        HolderGetter<Enchantment> enchantmentLookup =
                registries.lookupOrThrow(Registries.ENCHANTMENT);

        DataComponentMatchers silkTouchMatcher = DataComponentMatchers.Builder.components()
                .partial(
                        DataComponentPredicates.ENCHANTMENTS,
                        EnchantmentsPredicate.enchantments(
                                List.of(
                                        new EnchantmentPredicate(
                                                enchantmentLookup.getOrThrow(Enchantments.SILK_TOUCH),
                                                MinMaxBounds.Ints.atLeast(1)
                                        )
                                )
                        )
                )
                .build();

        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(AlternativesEntry.alternatives(

                                LootItem.lootTableItem(silkTouchBlock)
                                        .when(MatchTool.toolMatches(
                                                ItemPredicate.Builder.item()
                                                        .withComponents(silkTouchMatcher)
                                        )),

                                LootItem.lootTableItem(dropItem)
                                        .apply(SetItemCountFunction.setCount(
                                                UniformGenerator.between(min, max)
                                        ))
                                        .apply(ApplyExplosionDecay.explosionDecay())
                        ))
                );
    }
}


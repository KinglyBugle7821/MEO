package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.block.MEOBlockItemIds;
import net.numerikal.meo.registry.items.MEOItemIds;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MEOItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public MEOItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(MEOTags.Items.GREEN_MATERIALS)
                .addOptionalTag(ItemTags.LEAVES)
                .addOptionalTag(ItemTags.SAPLINGS)
                .add(BlockItemIds.ACACIA_LEAVES.item())
                .add(BlockItemIds.AZALEA.item())
                .add(BlockItemIds.AZALEA_LEAVES.item())
                .add(BlockItemIds.BIG_DRIPLEAF.item())
                .add(BlockItemIds.BIRCH_LEAVES.item())
                .add(BlockItemIds.CACTUS.item())
                .add(BlockItemIds.CACTUS_FLOWER.item())
                .add(BlockItemIds.CHERRY_LEAVES.item())
                .add(BlockItemIds.CRIMSON_ROOTS.item())
                .add(BlockItemIds.DARK_OAK_LEAVES.item())
                .add(BlockItemIds.DRIED_KELP_BLOCK.item())
                .add(BlockItemIds.FERN.item())
                .add(BlockItemIds.FLOWERING_AZALEA.item())
                .add(BlockItemIds.FLOWERING_AZALEA_LEAVES.item())
                .add(BlockItemIds.FIREFLY_BUSH.item())
                .add(BlockItemIds.GLOW_BERRY_CROP.item())
                .add(BlockItemIds.GLOW_LICHEN.item())
                .add(BlockItemIds.HANGING_ROOTS.item())
                .add(BlockItemIds.JUNGLE_LEAVES.item())
                .add(BlockItemIds.KELP.item())
                .add(BlockItemIds.LILY_PAD.item())
                .add(BlockItemIds.LARGE_FERN.item())
                .add(BlockItemIds.MANGROVE_LEAVES.item())
                .add(BlockItemIds.MANGROVE_PROPAGULE.item())
                .add(BlockItemIds.MANGROVE_ROOTS.item())
                .add(BlockItemIds.MELON.item())
                .add(BlockItemIds.MOSS_BLOCK.item())
                .add(BlockItemIds.MOSS_CARPET.item())
                .add(BlockItemIds.NETHER_SPROUTS.item())
                .add(BlockItemIds.OAK_LEAVES.item())
                .add(BlockItemIds.PALE_HANGING_MOSS.item())
                .add(BlockItemIds.PALE_OAK_LEAVES.item())
                .add(BlockItemIds.PALE_MOSS_BLOCK.item())
                .add(BlockItemIds.PALE_MOSS_CARPET.item())
                .add(BlockItemIds.PINK_PETALS.item())
                .add(BlockItemIds.PITCHER_PLANT.item())
                .add(BlockItemIds.BUSH.item())
                .add(BlockItemIds.CRIMSON_FUNGUS.item())
                .add(BlockItemIds.RED_MUSHROOM.item())
                .add(BlockItemIds.SEA_PICKLE.item())
                .add(BlockItemIds.SEAGRASS.item())
                .add(BlockItemIds.SHORT_GRASS.item())
                .add(BlockItemIds.SMALL_DRIPLEAF.item())
                .add(BlockItemIds.SPORE_BLOSSOM.item())
                .add(BlockItemIds.SPRUCE_LEAVES.item())
                .add(BlockItemIds.SUGAR_CANE.item())
                .add(BlockItemIds.SWEET_BERRY_CROP.item())
                .add(BlockItemIds.TALL_GRASS.item())
                .add(BlockItemIds.TORCHFLOWER.item())
                .add(BlockItemIds.TWISTING_VINES.item())
                .add(BlockItemIds.VINE.item())
                .add(BlockItemIds.WARPED_ROOTS.item())
                .add(BlockItemIds.WARPED_FUNGUS.item())
                .add(BlockItemIds.WARPED_WART_BLOCK.item())
                .add(BlockItemIds.WEEPING_VINES.item())
                .add(BlockItemIds.WILDFLOWERS.item())
                .add(BlockItemIds.WITHER_ROSE.item())
                .add(ItemIds.APPLE)
                .add(ItemIds.BEETROOT)
                .add(BlockItemIds.CARROT_CROP.item())
                .add(ItemIds.DRIED_KELP)
                .add(ItemIds.MELON_SLICE)
                .add(BlockItemIds.CAKE.item());

        builder(MEOTags.Items.BROWN_MATERIALS)
                .add(BlockItemIds.BROWN_MUSHROOM.item())
                .add(BlockItemIds.HAY_BLOCK.item())
                .add(BlockItemIds.MUSHROOM_STEM.item())
                .add(BlockItemIds.BROWN_MUSHROOM_BLOCK.item())
                .add(BlockItemIds.RED_MUSHROOM_BLOCK.item())
                .add(BlockItemIds.LEAF_LITTER.item())
                .add(BlockItemIds.SHORT_DRY_GRASS.item())
                .add(BlockItemIds.TALL_DRY_GRASS.item())
                .add(BlockItemIds.NETHER_WART.item())
                .add(BlockItemIds.NETHER_WART_BLOCK.item())
                .add(BlockItemIds.SHROOMLIGHT.item())
                .add(BlockItemIds.CARVED_PUMPKIN.item())
                .add(ItemIds.WHEAT)
                .add(ItemIds.BREAD)
                .add(ItemIds.COOKIE)
                .add(ItemIds.BAKED_POTATO)
                .add(ItemIds.PUMPKIN_PIE);

        List<Item> roughWools = MEOItems.ROUGH_WOOL.asList();
        for (int dyeIndex = 0; dyeIndex < roughWools.size(); dyeIndex++) {
            builder(MEOTags.Items.ROUGH_WOOLS)
                    .add(MEOItemIds.ROUGH_WOOL.asList().get(dyeIndex));
            builder(MEOTags.Items.YARNS)
                    .add(MEOItemIds.YARN.asList().get(dyeIndex));
            builder(MEOTags.Items.WOVEN_CLOTHS)
                    .add(MEOItemIds.WOVEN_CLOTH.asList().get(dyeIndex));
        }
        builder(MEOTags.Items.SALTS)
                .add(MEOItemIds.ROUGH_SALT)
                .add(MEOItemIds.TABLE_SALT);
        builder(MEOTags.Items.DRIED_POTTERY)
                .add(MEOBlockItemIds.DRIED_CLAY_COOKING_POT.item())
                .add(MEOBlockItemIds.DRIED_CLAY_JUG.item())
                .add(MEOBlockItemIds.DRIED_CLAY_BOWL.item())
                .add(MEOBlockItemIds.DRIED_CLAY_POTTERY_LID.item());
        builder(MEOTags.Items.STUMP_CRAFTING_REQUIRES_SWORD)
                .add(MEOItemIds.LEATHER_STRIP)
                .add(MEOItemIds.WATER_POUCH);
        builder(MEOTags.Items.STUMP_CRAFTING_REQUIRES_AXE)
                .add(MEOItemIds.WOODEN_STAKE)
                .add(MEOItemIds.WOODEN_SPLINT)
                .add(MEOBlockItemIds.CARPENTER_BENCH_BASE.item());
        builder(MEOTags.Items.LOG_BARKS)
                .add(MEOItemIds.OAK_BARK)
                .add(MEOItemIds.SPRUCE_BARK)
                .add(MEOItemIds.BIRCH_BARK)
                .add(MEOItemIds.JUNGLE_BARK)
                .add(MEOItemIds.ACACIA_BARK)
                .add(MEOItemIds.DARK_OAK_BARK)
                .add(MEOItemIds.MANGROVE_BARK)
                .add(MEOItemIds.CHERRY_BARK)
                .add(MEOItemIds.PALE_OAK_BARK)
                .add(MEOItemIds.CRIMSON_BARK)
                .add(MEOItemIds.WARPED_BARK);
        builder(MEOTags.Items.WOOD_CHIPS)
                .add(MEOItemIds.OAK_WOOD_CHIP)
                .add(MEOItemIds.SPRUCE_WOOD_CHIP)
                .add(MEOItemIds.BIRCH_WOOD_CHIP)
                .add(MEOItemIds.JUNGLE_WOOD_CHIP)
                .add(MEOItemIds.ACACIA_WOOD_CHIP)
                .add(MEOItemIds.DARK_OAK_WOOD_CHIP)
                .add(MEOItemIds.MANGROVE_WOOD_CHIP)
                .add(MEOItemIds.CHERRY_WOOD_CHIP)
                .add(MEOItemIds.PALE_OAK_WOOD_CHIP)
                .add(MEOItemIds.CRIMSON_WOOD_CHIP)
                .add(MEOItemIds.WARPED_WOOD_CHIP);
        builder(MEOTags.Items.PLANKS)
                .add(MEOItemIds.OAK_PLANK)
                .add(MEOItemIds.SPRUCE_PLANK)
                .add(MEOItemIds.BIRCH_PLANK)
                .add(MEOItemIds.JUNGLE_PLANK)
                .add(MEOItemIds.ACACIA_PLANK)
                .add(MEOItemIds.DARK_OAK_PLANK)
                .add(MEOItemIds.MANGROVE_PLANK)
                .add(MEOItemIds.CHERRY_PLANK)
                .add(MEOItemIds.PALE_OAK_PLANK)
                .add(MEOItemIds.CRIMSON_PLANK)
                .add(MEOItemIds.WARPED_PLANK);

        builder(MEOTags.Items.CAMPFIRE_FUELS)
                .addTag(MEOTags.Items.LOG_BARKS)
                .addTag(MEOTags.Items.WOOD_CHIPS)
                .addTag(MEOTags.Items.PLANKS)
                .addTag(ItemTags.LOGS_THAT_BURN);
        builder(MEOTags.Items.RAW_FOOD)
                .add(ItemIds.BEEF)
                .add(ItemIds.PORKCHOP)
                .add(ItemIds.RABBIT)
                .add(ItemIds.CHICKEN)
                .add(ItemIds.COD)
                .add(ItemIds.MUTTON)
                .add(ItemIds.SALMON)
                .add(BlockItemIds.KELP.item())
                .add(BlockItemIds.POTATO_CROP.item());
        builder(MEOTags.Items.DRIED_FOOD)
                .add(MEOItemIds.DRIED_BEEF)
                .add(MEOItemIds.DRIED_PORKCHOP)
                .add(MEOItemIds.DRIED_RABBIT)
                .add(MEOItemIds.DRIED_CHICKEN)
                .add(MEOItemIds.DRIED_COD)
                .add(MEOItemIds.DRIED_MUTTON)
                .add(MEOItemIds.DRIED_SALMON);
        builder(MEOTags.Items.FOODS_THAT_SPOIL)
                .add(BlockItemIds.CAKE.item())
                .add(ItemIds.SUSPICIOUS_STEW)
                .add(ItemIds.RABBIT_STEW)
                .add(ItemIds.COOKED_PORKCHOP)
                .add(MEOItemIds.DRIED_PORKCHOP)
                .add(MEOItemIds.SMOKED_PORKCHOP)
                .add(ItemIds.PUMPKIN_PIE)
                .add(ItemIds.COOKED_BEEF)
                .add(MEOItemIds.DRIED_BEEF)
                .add(MEOItemIds.SMOKED_BEEF)
                .add(ItemIds.BEETROOT_SOUP)
                .add(ItemIds.COOKED_CHICKEN)
                .add(MEOItemIds.DRIED_CHICKEN)
                .add(MEOItemIds.SMOKED_CHICKEN)
                .add(ItemIds.COOKED_MUTTON)
                .add(MEOItemIds.DRIED_MUTTON)
                .add(MEOItemIds.SMOKED_MUTTON)
                .add(ItemIds.COOKED_SALMON)
                .add(MEOItemIds.DRIED_SALMON)
                .add(MEOItemIds.SMOKED_SALMON)
                .add(ItemIds.MUSHROOM_STEW)
                .add(ItemIds.BAKED_POTATO)
                .add(ItemIds.BREAD)
                .add(ItemIds.COOKED_COD)
                .add(MEOItemIds.DRIED_COD)
                .add(MEOItemIds.SMOKED_COD)
                .add(ItemIds.COOKED_RABBIT)
                .add(MEOItemIds.DRIED_RABBIT)
                .add(MEOItemIds.SMOKED_RABBIT)
                .add(ItemIds.APPLE)
                .add(ItemIds.CHORUS_FRUIT)
                .add(BlockItemIds.CARROT_CROP.item())
                .add(ItemIds.BEEF)
                .add(ItemIds.PORKCHOP)
                .add(ItemIds.RABBIT)
                .add(ItemIds.COOKIE)
                .add(BlockItemIds.GLOW_BERRY_CROP.item())
                .add(ItemIds.MELON_SLICE)
                .add(ItemIds.CHICKEN)
                .add(ItemIds.COD)
                .add(ItemIds.MUTTON)
                .add(ItemIds.SALMON)
                .add(BlockItemIds.SWEET_BERRY_CROP.item())
                .add(ItemIds.BEETROOT)
                .add(ItemIds.DRIED_KELP)
                .add(BlockItemIds.POTATO_CROP.item())
                .add(ItemIds.PUFFERFISH)
                .add(ItemIds.TROPICAL_FISH);

        builder(MEOTags.Items.STEEL_MATERIAL)
                .add(MEOItemIds.STEEL_INGOT);

        builder(ItemTags.HEAD_ARMOR)
                .add(MEOItemIds.STEEL_HELMET);
        builder(ItemTags.CHEST_ARMOR)
                .add(MEOItemIds.STEEL_CHESTPLATE);
        builder(ItemTags.LEG_ARMOR)
                .add(MEOItemIds.STEEL_LEGGINGS);
        builder(ItemTags.FOOT_ARMOR)
                .add(MEOItemIds.STEEL_BOOTS);

        builder(ItemTags.SWORDS)
                .add(MEOItemIds.FLINT_KNIFE)
                .add(MEOItemIds.STEEL_SWORD);
        builder(ItemTags.PICKAXES)
                .add(MEOItemIds.FLINT_PICK)
                .add(MEOItemIds.STEEL_PICKAXE);
        builder(ItemTags.AXES)
                .add(MEOItemIds.FLINT_FLAKE)
                .add(MEOItemIds.FLINT_HATCHET)
                .add(MEOItemIds.STEEL_AXE);
        builder(ItemTags.SPEARS)
                .add(MEOItemIds.FLINT_SPEAR)
                .add(MEOItemIds.STEEL_SPEAR);
        builder(ItemTags.HOES)
                .add(MEOItemIds.FLINT_HOE)
                .add(MEOItemIds.STEEL_HOE);
        builder(ItemTags.SHOVELS)
                .add(MEOItemIds.FLINT_SPADE)
                .add(MEOItemIds.STEEL_SHOVEL);

        builder(MEOTags.Items.WOOD_LEVEL_AXE)
                .add(MEOItemIds.FLINT_FLAKE)
                .add(MEOItemIds.FLINT_HATCHET)
                .add(ItemIds.WOODEN_AXE)
                .add(ItemIds.GOLDEN_AXE);
        builder(MEOTags.Items.COPPER_LEVEL_AXE)
                .add(ItemIds.COPPER_AXE)
                .add(ItemIds.STONE_AXE);
        builder(MEOTags.Items.IRON_LEVEL_AXE)
                .add(ItemIds.IRON_AXE);
        builder(MEOTags.Items.DIAMOND_LEVEL_AXE)
                .add(ItemIds.DIAMOND_AXE)
                .add(MEOItemIds.STEEL_AXE)
                .add(ItemIds.NETHERITE_AXE);

        builder(MEOTags.Items.WOOD_LEVEL_PICKAXE)
                .add(MEOItemIds.FLINT_PICK)
                .add(ItemIds.WOODEN_PICKAXE)
                .add(ItemIds.GOLDEN_PICKAXE);
        builder(MEOTags.Items.COPPER_LEVEL_PICKAXE)
                .add(ItemIds.COPPER_PICKAXE)
                .add(ItemIds.STONE_PICKAXE);
        builder(MEOTags.Items.IRON_LEVEL_PICKAXE)
                .add(ItemIds.IRON_PICKAXE);
        builder(MEOTags.Items.DIAMOND_LEVEL_PICKAXE)
                .add(ItemIds.DIAMOND_PICKAXE)
                .add(MEOItemIds.STEEL_PICKAXE)
                .add(ItemIds.NETHERITE_PICKAXE);

        builder(ItemTags.LOGS)
                .add(MEOItemIds.OAK_LOG_ITEM)
                .add(MEOItemIds.SPRUCE_LOG_ITEM)
                .add(MEOItemIds.BIRCH_LOG_ITEM)
                .add(MEOItemIds.JUNGLE_LOG_ITEM)
                .add(MEOItemIds.ACACIA_LOG_ITEM)
                .add(MEOItemIds.DARK_OAK_LOG_ITEM)
                .add(MEOItemIds.MANGROVE_LOG_ITEM)
                .add(MEOItemIds.CHERRY_LOG_ITEM)
                .add(MEOItemIds.PALE_OAK_LOG_ITEM)
                .add(MEOItemIds.CRIMSON_LOG_ITEM)
                .add(MEOItemIds.WARPED_LOG_ITEM);

        builder(ItemTags.OAK_LOGS).add(MEOItemIds.OAK_LOG_ITEM);
        builder(ItemTags.SPRUCE_LOGS).add(MEOItemIds.SPRUCE_LOG_ITEM);
        builder(ItemTags.BIRCH_LOGS).add(MEOItemIds.BIRCH_LOG_ITEM);
        builder(ItemTags.JUNGLE_LOGS).add(MEOItemIds.JUNGLE_LOG_ITEM);
        builder(ItemTags.ACACIA_LOGS).add(MEOItemIds.ACACIA_LOG_ITEM);
        builder(ItemTags.DARK_OAK_LOGS).add(MEOItemIds.DARK_OAK_LOG_ITEM);
        builder(ItemTags.MANGROVE_LOGS).add(MEOItemIds.MANGROVE_LOG_ITEM);
        builder(ItemTags.CHERRY_LOGS).add(MEOItemIds.CHERRY_LOG_ITEM);
        builder(ItemTags.PALE_OAK_LOGS).add(MEOItemIds.PALE_OAK_LOG_ITEM);
        builder(ItemTags.CRIMSON_STEMS).add(MEOItemIds.CRIMSON_LOG_ITEM);
        builder(ItemTags.WARPED_STEMS).add(MEOItemIds.WARPED_LOG_ITEM);

        builder(ItemTags.LOGS_THAT_BURN)
                .add(MEOItemIds.OAK_LOG_ITEM)
                .add(MEOItemIds.SPRUCE_LOG_ITEM)
                .add(MEOItemIds.BIRCH_LOG_ITEM)
                .add(MEOItemIds.JUNGLE_LOG_ITEM)
                .add(MEOItemIds.ACACIA_LOG_ITEM)
                .add(MEOItemIds.DARK_OAK_LOG_ITEM)
                .add(MEOItemIds.MANGROVE_LOG_ITEM)
                .add(MEOItemIds.CHERRY_LOG_ITEM)
                .add(MEOItemIds.PALE_OAK_LOG_ITEM)
                .add(MEOBlockItemIds.BREAKING_OAK_LOG)
                .add(MEOBlockItemIds.BREAKING_SPRUCE_LOG)
                .add(MEOBlockItemIds.BREAKING_BIRCH_LOG)
                .add(MEOBlockItemIds.BREAKING_JUNGLE_LOG)
                .add(MEOBlockItemIds.BREAKING_ACACIA_LOG)
                .add(MEOBlockItemIds.BREAKING_DARK_OAK_LOG)
                .add(MEOBlockItemIds.BREAKING_CHERRY_LOG)
                .add(MEOBlockItemIds.BREAKING_PALE_OAK_LOG);

        builder(MEOTags.Items.CAP).add(ItemIds.LEATHER_HELMET);
        builder(MEOTags.Items.TUNIC).add(ItemIds.LEATHER_CHESTPLATE);
        builder(MEOTags.Items.PANTS).add(ItemIds.LEATHER_LEGGINGS);
        builder(MEOTags.Items.BOOTS).add(ItemIds.LEATHER_BOOTS);

        builder(MEOTags.Items.REPAIRS_FLINT_TOOL).add(ItemIds.FLINT);
    }
}

package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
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
                .addTag(MEOTags.Items.PLANKS);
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

        builder(ItemTags.LOGS_THAT_BURN)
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

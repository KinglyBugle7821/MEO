package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.block.Blocks;
import net.numerikal.meo.MEO;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.recipes.CookingPotRecipe;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class MEORecipeProvider extends FabricRecipeProvider {
    public MEORecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                shaped(RecipeCategory.MISC, MEOBlocks.STONE_BEDDING, 1)
                        .pattern("bb")
                        .define('b', MEOItems.ROCK)
                        .unlockedBy(getHasName(MEOItems.ROCK), has(MEOItems.ROCK))
                        .save(output);
                shaped(RecipeCategory.MISC, MEOBlocks.THATCH_BEDROLL, 1)
                        .pattern("bb")
                        .define('b', MEOBlocks.THATCH)
                        .unlockedBy(getHasName(MEOBlocks.THATCH.asItem()), has(MEOBlocks.THATCH.asItem()))
                        .save(output);
                shaped(RecipeCategory.MISC, MEOBlocks.CAMPFIRE_BASE, 1)
                        .pattern("bb")
                        .define('b', MEOTags.LOG_BARKS)
                        .unlockedBy(getHasName(MEOItems.OAK_BARK), has(MEOItems.OAK_BARK))
                        .save(output);
                shaped(RecipeCategory.MISC, MEOBlocks.THATCH, 2)
                        .pattern("bb")
                        .define('b', MEOItems.DRIED_GRASS_SHEAF)
                        .unlockedBy(getHasName(MEOItems.DRIED_GRASS_SHEAF), has(MEOItems.DRIED_GRASS_SHEAF))
                        .save(output);

                shapeless(RecipeCategory.MISC, MEOItems.TINDER_BUNDLE, 2)
                        .requires(MEOTags.WOOD_CHIPS)
                        .requires(MEOTags.LOG_BARKS)
                        .unlockedBy(getHasName(MEOItems.OAK_BARK), has(MEOItems.OAK_BARK))
                        .save(output);
                shapeless(RecipeCategory.MISC, Items.STICK, 2)
                        .requires(MEOBlocks.FALLEN_BRANCH, 1)
                        .unlockedBy(getHasName(MEOBlocks.FALLEN_BRANCH), has(MEOBlocks.FALLEN_BRANCH))
                        .save(output);
                shapeless(RecipeCategory.MISC, Items.FLINT)
                        .requires(MEOItems.GRAVEL_CLUMP, 2)
                        .unlockedBy(getHasName(MEOItems.GRAVEL_CLUMP), has(MEOItems.GRAVEL_CLUMP))
                        .save(output);
                shapeless(RecipeCategory.MISC, MEOBlocks.FLINT_NODULE)
                        .requires(MEOItems.GRAVEL_CLUMP, 4)
                        .unlockedBy(getHasName(MEOItems.GRAVEL_CLUMP), has(MEOItems.GRAVEL_CLUMP))
                        .save(output);

                shapeless(RecipeCategory.MISC, MEOItems.BANDAGE_WITH_HERBAL_POULTICE)
                        .requires(MEOItems.BANDAGE)
                        .requires(Items.DANDELION)
                        .unlockedBy(getHasName(MEOItems.BANDAGE), has(MEOItems.BANDAGE))
                        .save(output);
                shapeless(RecipeCategory.MISC, MEOItems.CLAY_LUMP, 2)
                        .requires(MEOItems.CLAY_CLUMP, 2)
                        .requires(MEOItems.DIRT_CLUMP, 2)
                        .unlockedBy(getHasName(MEOItems.CLAY_CLUMP), has(MEOItems.CLAY_CLUMP))
                        .save(output);
                shapeless(RecipeCategory.MISC, Items.CLAY_BALL, 2)
                        .requires(MEOItems.CLAY_CLUMP, 4)
                        .unlockedBy(getHasName(MEOItems.CLAY_CLUMP), has(MEOItems.CLAY_CLUMP))
                        .save(output);
                shapeless(RecipeCategory.MISC, MEOBlocks.LOOSE_DIRT)
                        .requires(MEOItems.DIRT_CLUMP, 4)
                        .unlockedBy(getHasName(MEOItems.DIRT_CLUMP), has(MEOItems.DIRT_CLUMP))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.GRAVEL)
                        .requires(MEOBlocks.FLINT_NODULE.asItem(), 4)
                        .unlockedBy(getHasName(MEOBlocks.FLINT_NODULE.asItem()), has(MEOBlocks.FLINT_NODULE.asItem()))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.MUD)
                        .requires(MEOItems.MUD_CLUMP, 4)
                        .unlockedBy(getHasName(MEOItems.MUD_CLUMP), has(MEOItems.MUD_CLUMP))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.SAND)
                        .requires(MEOItems.SAND_CLUMP, 4)
                        .unlockedBy(getHasName(MEOItems.SAND_CLUMP), has(MEOItems.SAND_CLUMP))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.RED_SAND)
                        .requires(MEOItems.RED_SAND_CLUMP, 4)
                        .unlockedBy(getHasName(MEOItems.RED_SAND_CLUMP), has(MEOItems.RED_SAND_CLUMP))
                        .save(output);

                // A single-ingredient cooking pot recipe. Recipes like this act as
                // the per-slot fallback when no composite meal matches.
                ResourceKey<Recipe<?>> boiledBeefId = ResourceKey.create(Registries.RECIPE, MEO.id("boiled_beef"));
                CookingPotRecipe boiledBeef = new CookingPotRecipe(
                        List.of(Ingredient.of(Items.BEEF)),
                        new ItemStackTemplate(Items.COOKED_BEEF),
                        Optional.of(true),
                        20 * 20,
                        Optional.empty()
                );
                output.accept(boiledBeefId, boiledBeef, null);
            }
        };
    }
    @Override
    public String getName() {
        return "MEORecipeProvider";
    }
}

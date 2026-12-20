package net.numerikal.meo.client.datagen;

import com.google.common.collect.Maps;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.numerikal.meo.MEO;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.recipes.*;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.util.MEOClassifiers;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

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
                Map<Character, Ingredient> key = Maps.newLinkedHashMap();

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
                        .define('b', MEOTags.Items.LOG_BARKS)
                        .unlockedBy(getHasName(MEOItems.OAK_BARK), has(MEOItems.OAK_BARK))
                        .save(output);
                shaped(RecipeCategory.MISC, MEOBlocks.THATCH, 2)
                        .pattern("bb")
                        .define('b', MEOItems.DRIED_GRASS_SHEAF)
                        .unlockedBy(getHasName(MEOItems.DRIED_GRASS_SHEAF), has(MEOItems.DRIED_GRASS_SHEAF))
                        .save(output);

                shapeless(RecipeCategory.MISC, MEOItems.TABLE_SALT, 1)
                        .requires(MEOItems.ROUGH_SALT)
                        .unlockedBy(getHasName(MEOItems.ROUGH_SALT), has(MEOItems.ROUGH_SALT))
                        .save(output);
                shapeless(RecipeCategory.MISC, MEOItems.TINDER_BUNDLE, 2)
                        .requires(MEOTags.Items.WOOD_CHIPS)
                        .requires(MEOTags.Items.LOG_BARKS)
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

                //Roof and wall frames
                for (MEOClassifiers.Logs logs : MEOClassifiers.Logs.values()){
                    ResourceKey<Recipe<?>> roofFramesId = ResourceKey.create(Registries.RECIPE, MEO.id(logs.getIdentifier() + "_roof_frame"));
                    Block roofFrameBlock = roofFrameFor(logs);
                    Item woodChipItem = woodChipFor(logs);
                    key.put('s', Ingredient.of(Items.STICK));
                    key.put('k', Ingredient.of(MEOItems.WOODEN_STAKE));
                    key.put('t', Ingredient.of(MEOItems.TWINE));
                    key.put('c', Ingredient.of(woodChipItem));
                    StumpRecipe roofFrames = new StumpRecipe(
                            ShapedRecipePattern.of(
                                    key,
                                    "s  ",
                                    "tk ",
                                    "cts"
                            ), new ItemStackTemplate(roofFrameBlock.asItem(), 3)
                    );
                    output.accept(roofFramesId, roofFrames, null);

                    key.remove('k');

                    ResourceKey<Recipe<?>> wallFramesId = ResourceKey.create(Registries.RECIPE, MEO.id(logs.getIdentifier() + "_wall_frame"));
                    Block wallFrameBlock = wallFrameFor(logs);
                    StumpRecipe wallFrames = new StumpRecipe(
                            ShapedRecipePattern.of(
                                    key,
                                    " s ",
                                    "sts",
                                    "cs "
                            ), new ItemStackTemplate(wallFrameBlock.asItem(), 3)
                    );
                    output.accept(wallFramesId, wallFrames, null);
                    key.clear();
                }

                //Arrow
                key.put('a', Ingredient.of(MEOItems.FLINT_ARROWHEAD));
                key.put('t', Ingredient.of(MEOItems.TWINE));
                key.put('s', Ingredient.of(Items.STICK));
                key.put('f', Ingredient.of(Items.FEATHER));

                ResourceKey<Recipe<?>> arrowId = ResourceKey.create(Registries.RECIPE, MEO.id("arrow"));
                StumpRecipe arrow = new StumpRecipe(
                        ShapedRecipePattern.of(
                                key,
                                "a ",
                                "st",
                                "f "
                        ), new ItemStackTemplate(Items.ARROW, 2)
                );
                output.accept(arrowId, arrow, null);
                key.clear();

                //Cookable food
                for (MEOClassifiers.CookableFood cookableFood : MEOClassifiers.CookableFood.values()){
                    ResourceKey<Recipe<?>> foodGrillingId = ResourceKey.create(Registries.RECIPE, MEO.id(cookableFood.getCookedFoodIdentifier() + "_from_" + cookableFood.getRawFoodIdentifier() + "_grilling"));
                    GrillingRecipe food = new GrillingRecipe(
                            new ItemStackTemplate(cookedCookingFoodFor(cookableFood)),
                            Ingredient.of(rawCookingFoodFor(cookableFood))
                    );
                    output.accept(foodGrillingId, food, null);

                    ResourceKey<Recipe<?>> foodBurningId = ResourceKey.create(Registries.RECIPE, MEO.id("ash_from_" + cookableFood.getCookedFoodIdentifier() + "_grilling"));
                    GrillingRecipe ash = new GrillingRecipe(
                            new ItemStackTemplate(MEOItems.ASH),
                            Ingredient.of(cookedCookingFoodFor(cookableFood))
                    );
                    output.accept(foodBurningId, ash, null);
                }

                //Flint headed tools except spear
                for (MEOClassifiers.FlintHeadedTools flintHeadedTool : MEOClassifiers.FlintHeadedTools.values()) {
                    key.put('h', Ingredient.of(flintToolHeadFor(flintHeadedTool)));
                    key.put('t', Ingredient.of(MEOItems.TWINE));
                    key.put('s', Ingredient.of(Items.STICK));

                    ResourceKey<Recipe<?>> flintToolId = ResourceKey.create(Registries.RECIPE, MEO.id(flintHeadedTool.getIdentifier()));
                    StumpRecipe flintTool = new StumpRecipe(
                            ShapedRecipePattern.of(
                                    key,
                                    "ht",
                                    " s"
                            ), new ItemStackTemplate(flintToolFor(flintHeadedTool))
                    );
                    output.accept(flintToolId, flintTool, null);
                    key.clear();
                }

                //Flint Spear
                key.put('h', Ingredient.of(MEOItems.FLINT_SPEAR_HEAD));
                key.put('s', Ingredient.of(Items.STICK));
                key.put('t', Ingredient.of(MEOItems.TWINE));

                ResourceKey<Recipe<?>> flintSpearId = ResourceKey.create(Registries.RECIPE, MEO.id("flint_spear"));
                StumpRecipe flintSpear = new StumpRecipe(
                        ShapedRecipePattern.of(
                                key,
                                " th",
                                " st",
                                "s  "
                        ), new ItemStackTemplate(MEOItems.FLINT_SPEAR)
                );
                output.accept(flintSpearId, flintSpear, null);
                key.clear();

                //Bandage
                key.put('g', Ingredient.of(MEOItems.DRIED_GRASS_SHEAF));
                key.put('t', Ingredient.of(MEOItems.TWINE));
                ResourceKey<Recipe<?>> bandageId = ResourceKey.create(Registries.RECIPE, MEO.id("bandage"));
                StumpRecipe bandage = new StumpRecipe(
                        ShapedRecipePattern.of(
                                key,
                                " g ",
                                "gtg",
                                " g "
                        ), new ItemStackTemplate((MEOItems.BANDAGE))
                );
                output.accept(bandageId, bandage, null);
                key.clear();

                for (MEOClassifiers.ClayPotteries clayPottery : MEOClassifiers.ClayPotteries.values()){
                    ResourceKey<Recipe<?>> potteryId = ResourceKey.create(Registries.RECIPE, MEO.id(clayPottery.getIdentifier() + "_firing"));
                    PotteryFiringRecipe pottery = new PotteryFiringRecipe(
                            new ItemStackTemplate(clayPotteryFor(clayPottery).asItem()),
                            Ingredient.of(driedClayPotteryFor(clayPottery))
                    );
                    output.accept(potteryId, pottery, null);
                }

                for (MEOClassifiers.DriableFood driableFood : MEOClassifiers.DriableFood.values()){
                    ResourceKey<Recipe<?>> driedFoodId = ResourceKey.create(Registries.RECIPE, MEO.id("dried_" + driableFood.getIdentifier() + "_from_" + driableFood.getIdentifier() + "_drying"));
                    DryingRecipe driedFood = new DryingRecipe(
                            new ItemStackTemplate(driedDryingFoodFor(driableFood)),
                            Ingredient.of(rawDryingFoodFor(driableFood))
                    );
                    output.accept(driedFoodId, driedFood, null);
                }

                //Wooden Mesh
                key.put('s', Ingredient.of(Items.STICK));
                key.put('t', Ingredient.of(MEOItems.TWINE));
                ResourceKey<Recipe<?>> woodenMeshId = ResourceKey.create(Registries.RECIPE, MEO.id("wooden_mesh"));
                StumpRecipe woodenMesh = new StumpRecipe(
                        ShapedRecipePattern.of(
                                key,
                                "tst",
                                "sts",
                                "tst"
                        ), new ItemStackTemplate((MEOItems.WOODEN_MESH))
                );
                output.accept(woodenMeshId, woodenMesh, null);
                key.clear();

                //Food Smoking
                for (MEOClassifiers.DriableFood smokableFood : MEOClassifiers.DriableFood.values()) {
                    ResourceKey<Recipe<?>> smokedFoodId = ResourceKey.create(Registries.RECIPE, MEO.id("smoked_" + smokableFood.getIdentifier() + "_from_dried_" + smokableFood.getIdentifier() + "_smoking"));
                    SmokingRecipe smokedFood = new SmokingRecipe(
                            new ItemStackTemplate(smokedFoodFor(smokableFood)),
                            Ingredient.of(driedDryingFoodFor(smokableFood))
                    );
                    output.accept(smokedFoodId, smokedFood, null);

                    ResourceKey<Recipe<?>> cookingFoodId = ResourceKey.create(Registries.RECIPE, MEO.id("cooked_" + smokableFood.getIdentifier() + "_from_raw_" + smokableFood.getIdentifier() + "_smoking"));
                    SmokingRecipe cookingFood = new SmokingRecipe(
                            new ItemStackTemplate(cookedDryingFoodFor(smokableFood)),
                            Ingredient.of(rawDryingFoodFor(smokableFood))
                    );
                    output.accept(cookingFoodId, cookingFood, null);
                }

                for (DyeColor color : DyeColor.values()) {
                    Item roughWool = MEOItems.ROUGH_WOOL.pick(color);
                    key.put('w', Ingredient.of(roughWool));
                    ResourceKey<Recipe<?>> yarnRecipeId = ResourceKey.create(Registries.RECIPE, MEO.id(color.getName() + "_yarn_from_"+ color.getName() +"_rough_wool"));
                    StumpRecipe yarn = new StumpRecipe(
                            ShapedRecipePattern.of(key, "www"),
                            new ItemStackTemplate(MEOItems.YARN.pick(color))
                    );
                    output.accept(yarnRecipeId, yarn, null);
                    key.clear();
                }

                List<Item> dyes = Items.DYE.asList();
                List<Item> roughWools = MEOItems.ROUGH_WOOL.asList();
                List<Item> yarns = MEOItems.YARN.asList();
                for (int dyeIndex = 0; dyeIndex < dyes.size(); ++dyeIndex) {
                    Item dye = dyes.get(dyeIndex);

                    Item dyedRoughWool = roughWools.get(dyeIndex);
                    Stream<Item> sourceRoughWools = roughWools.stream().filter(item -> !item.equals(dyedRoughWool));

                    ResourceKey<Recipe<?>> roughWoolRecoloringRecipeId = ResourceKey.create(
                            Registries.RECIPE,
                            MEO.id("dye_" + DyeColor.values()[dyeIndex].getName() + "_rough_wool")
                    );
                    CookingPotRecipe roughWoolRecoloringRecipe = new CookingPotRecipe(
                            List.of(Ingredient.of(sourceRoughWools), Ingredient.of(dye)),
                            new ItemStackTemplate(dyedRoughWool),
                            Optional.of(true),
                            Optional.of(false),
                            20 * 20,
                            Optional.empty()
                    );
                    output.accept(roughWoolRecoloringRecipeId, roughWoolRecoloringRecipe, null);

                    Item dyedYarn = yarns.get(dyeIndex);
                    Stream<Item> sourceYarns = yarns.stream().filter(item -> !item.equals(dyedYarn));

                    ResourceKey<Recipe<?>> yarnRecoloringRecipeId = ResourceKey.create(
                            Registries.RECIPE,
                            MEO.id("dye_" + DyeColor.values()[dyeIndex].getName() + "_yarn")
                    );
                    CookingPotRecipe yarnRecoloringRecipe = new CookingPotRecipe(
                            List.of(Ingredient.of(sourceYarns), Ingredient.of(dye)),
                            new ItemStackTemplate(dyedYarn),
                            Optional.of(true),
                            Optional.of(false),
                            20 * 20,
                            Optional.empty()
                    );
                    output.accept(yarnRecoloringRecipeId, yarnRecoloringRecipe, null);
                }

                key.put('s', Ingredient.of(MEOItems.DRIED_GRASS_SHEAF));
                key.put('m', Ingredient.of(MEOItems.WOODEN_MESH));
                key.put('t', Ingredient.of(MEOItems.TWINE));
                ResourceKey<Recipe<?>> wovenBasketId = ResourceKey.create(Registries.RECIPE, MEO.id("woven_basket"));
                StumpRecipe wovenBasket = new StumpRecipe(
                        ShapedRecipePattern.of(
                                key,
                                "sts",
                                "tmt",
                                "sts"
                        ), new ItemStackTemplate(MEOBlocks.WOVEN_BASKET.asItem())
                );
                output.accept(wovenBasketId, wovenBasket, null);
                key.clear();

                key.put('l', Ingredient.of(MEOItems.DRIED_LEATHER));
                key.put('t', Ingredient.of(MEOItems.TWINE));
                ResourceKey<Recipe<?>> leatherHelmetId = ResourceKey.create(Registries.RECIPE, MEO.id("leather_helmet"));
                ResourceKey<Recipe<?>> leatherChestplateId = ResourceKey.create(Registries.RECIPE, MEO.id("leather_chestplate"));
                ResourceKey<Recipe<?>> leatherLeggingsId = ResourceKey.create(Registries.RECIPE, MEO.id("leather_leggings"));
                ResourceKey<Recipe<?>> leatherBootsId = ResourceKey.create(Registries.RECIPE, MEO.id("leather_boots"));
                StumpRecipe leatherHelmet = new StumpRecipe(
                        ShapedRecipePattern.of(key,
                                "lll",
                                "ltl"),
                        new ItemStackTemplate(Items.LEATHER_HELMET)
                );
                StumpRecipe leatherChestplate = new StumpRecipe(
                        ShapedRecipePattern.of(key,
                                "ltl",
                                "lll",
                                "lll"),
                        new ItemStackTemplate(Items.LEATHER_CHESTPLATE)
                );
                StumpRecipe leatherLeggings = new StumpRecipe(
                        ShapedRecipePattern.of(key,
                                "lll",
                                "ltl",
                                "l l"),
                        new ItemStackTemplate(Items.LEATHER_LEGGINGS)
                );
                StumpRecipe leatherBoots = new StumpRecipe(
                        ShapedRecipePattern.of(key,
                                "ltl",
                                "l l"),
                        new ItemStackTemplate(Items.LEATHER_BOOTS)
                );
                output.accept(leatherHelmetId, leatherHelmet, null);
                output.accept(leatherChestplateId, leatherChestplate, null);
                output.accept(leatherLeggingsId, leatherLeggings, null);
                output.accept(leatherBootsId, leatherBoots, null);
                key.clear();

                for (int dyeIndex = 0; dyeIndex < dyes.size(); dyeIndex++) {
                    key.put('w', Ingredient.of(MEOItems.WOVEN_CLOTH.asList().get(dyeIndex)));
                    key.put('t', Ingredient.of(MEOItems.TWINE));
                    key.put('l', Ingredient.of(Items.LEATHER_CHESTPLATE));

                    ResourceKey<Recipe<?>> furCloakId = ResourceKey.create(Registries.RECIPE, MEO.id("fur_cloak_from_" + DyeColor.values()[dyeIndex].getName() + "_woven_cloth"));
                    StumpRecipe furCloak = new StumpRecipe(
                            ShapedRecipePattern.of(key,
                                    "www",
                                    "tlt",
                                    "www"),
                            new ItemStackTemplate(MEOItems.FUR_CLOAK)
                    );
                    output.accept(furCloakId, furCloak, null);
                    key.clear();
                }

                for (MEOClassifiers.Logs logs : MEOClassifiers.Logs.values()) {
                    ResourceKey<Recipe<?>> plankId = ResourceKey.create(Registries.RECIPE, MEO.id(logs.getIdentifier() + "_plank"));
                    Item plankItem = plankFor(logs);
                    Item woodChipItem = woodChipFor(logs);
                    key.put('c', Ingredient.of(woodChipItem));
                    StumpRecipe plank = new StumpRecipe(
                            ShapedRecipePattern.of(
                                    key,
                                    "ccc",
                                    "ccc"
                            ), new ItemStackTemplate(plankItem, 2)
                    );
                    output.accept(plankId, plank, null);
                    key.clear();

                    ResourceKey<Recipe<?>> carpenterBenchId = ResourceKey.create(Registries.RECIPE, MEO.id("carpenter_bench_from_" + logs.getIdentifier() + "_plank"));
                    key.put('p', Ingredient.of(plankFor(logs)));
                    StumpRecipe carpenterBench = new StumpRecipe(
                            ShapedRecipePattern.of(
                                    key,
                                    "ppp"
                            ), new ItemStackTemplate(MEOBlocks.CARPENTER_BENCH_BASE.asItem())
                    );
                    output.accept(carpenterBenchId, carpenterBench, null);
                    key.clear();
                }
            }
        };
    }




    @Override
    public String getName() {
        return "MEORecipeProvider";
    }

    private Block driedClayPotteryFor(MEOClassifiers.ClayPotteries clayPotteries) {
        return switch (clayPotteries) {
            case CLAY_COOKING_POT -> MEOBlocks.DRIED_CLAY_COOKING_POT;
            case CLAY_JUG -> MEOBlocks.DRIED_CLAY_JUG;
            case CLAY_BOWL -> MEOBlocks.DRIED_CLAY_BOWL;
            case CLAY_POTTERY_LID -> MEOBlocks.DRIED_CLAY_POTTERY_LID;
        };
    }
    private Block clayPotteryFor(MEOClassifiers.ClayPotteries clayPotteries){
        return switch (clayPotteries) {
            case CLAY_COOKING_POT -> MEOBlocks.CLAY_COOKING_POT;
            case CLAY_JUG -> MEOBlocks.CLAY_JUG;
            case CLAY_BOWL -> MEOBlocks.CLAY_BOWL;
            case CLAY_POTTERY_LID -> MEOBlocks.CLAY_POTTERY_LID;
        };
    }
    private Item flintToolHeadFor(MEOClassifiers.FlintHeadedTools flintHeadedTools) {
        return switch (flintHeadedTools) {
            case FLINT_HATCHET -> MEOItems.FLINT_HATCHET_HEAD;
            case FLINT_PICK -> MEOItems.FLINT_PICK_HEAD;
            case FLINT_SPADE -> MEOItems.FLINT_SPADE_HEAD;
            case FLINT_HOE -> MEOItems.FLINT_HOE_HEAD;
            case FLINT_KNIFE -> MEOItems.FLINT_KNIFE_HEAD;
        };
    }
    private Item flintToolFor(MEOClassifiers.FlintHeadedTools flintHeadedTools) {
        return switch (flintHeadedTools) {
            case FLINT_HATCHET -> MEOItems.FLINT_HATCHET;
            case FLINT_PICK -> MEOItems.FLINT_PICK;
            case FLINT_SPADE -> MEOItems.FLINT_SPADE;
            case FLINT_HOE -> MEOItems.FLINT_HOE;
            case FLINT_KNIFE -> MEOItems.FLINT_KNIFE;
        };
    }
    private Item smokedFoodFor(MEOClassifiers.DriableFood driableFood) {
        return switch (driableFood) {
            case BEEF -> MEOItems.SMOKED_BEEF;
            case PORKCHOP -> MEOItems.SMOKED_PORKCHOP;
            case CHICKEN -> MEOItems.SMOKED_CHICKEN;
            case COD -> MEOItems.SMOKED_COD;
            case SALMON -> MEOItems.SMOKED_SALMON;
            case MUTTON -> MEOItems.SMOKED_MUTTON;
            case RABBIT -> MEOItems.SMOKED_RABBIT;
        };
    }
    private Item driedDryingFoodFor(MEOClassifiers.DriableFood driableFood) {
        return switch (driableFood) {
            case COD -> MEOItems.DRIED_COD;
            case SALMON -> MEOItems.DRIED_SALMON;
            case CHICKEN -> MEOItems.DRIED_CHICKEN;
            case BEEF -> MEOItems.DRIED_BEEF;
            case PORKCHOP -> MEOItems.DRIED_PORKCHOP;
            case MUTTON -> MEOItems.DRIED_MUTTON;
            case RABBIT -> MEOItems.DRIED_RABBIT;
        };
    }
    private Item cookedDryingFoodFor(MEOClassifiers.DriableFood driableFood) {
        return switch (driableFood){
            case COD -> Items.COOKED_COD;
            case SALMON -> Items.COOKED_SALMON;
            case CHICKEN -> Items.COOKED_CHICKEN;
            case BEEF -> Items.COOKED_BEEF;
            case PORKCHOP -> Items.COOKED_PORKCHOP;
            case MUTTON -> Items.COOKED_MUTTON;
            case RABBIT -> Items.COOKED_RABBIT;
        };
    }
    private Item rawDryingFoodFor(MEOClassifiers.DriableFood driableFood) {
        return switch (driableFood) {
            case COD -> Items.COD;
            case SALMON -> Items.SALMON;
            case CHICKEN -> Items.CHICKEN;
            case BEEF -> Items.BEEF;
            case PORKCHOP -> Items.PORKCHOP;
            case MUTTON -> Items.MUTTON;
            case RABBIT -> Items.RABBIT;
        };
    }
    private Item cookedCookingFoodFor(MEOClassifiers.CookableFood cookableFood) {
        return switch (cookableFood){
            case COD -> Items.COOKED_COD;
            case SALMON -> Items.COOKED_SALMON;
            case CHICKEN -> Items.COOKED_CHICKEN;
            case BEEF -> Items.COOKED_BEEF;
            case PORKCHOP -> Items.COOKED_PORKCHOP;
            case MUTTON -> Items.COOKED_MUTTON;
            case RABBIT -> Items.COOKED_RABBIT;
            case POTATO -> Items.BAKED_POTATO;
            case KELP -> Items.DRIED_KELP;
        };
    }
    private Item rawCookingFoodFor(MEOClassifiers.CookableFood cookableFood){
        return switch (cookableFood){
            case COD -> Items.COD;
            case SALMON -> Items.SALMON;
            case CHICKEN -> Items.CHICKEN;
            case BEEF -> Items.BEEF;
            case PORKCHOP -> Items.PORKCHOP;
            case MUTTON -> Items.MUTTON;
            case RABBIT -> Items.RABBIT;
            case POTATO -> Items.POTATO;
            case KELP -> Items.KELP;
        };
    }
    private Block wallFrameFor(MEOClassifiers.Logs logs) {
        return switch (logs) {
            case OAK -> MEOBlocks.OAK_WALL_FRAME;
            case SPRUCE -> MEOBlocks.SPRUCE_WALL_FRAME;
            case BIRCH -> MEOBlocks.BIRCH_WALL_FRAME;
            case JUNGLE -> MEOBlocks.JUNGLE_WALL_FRAME;
            case ACACIA -> MEOBlocks.ACACIA_WALL_FRAME;
            case DARK_OAK -> MEOBlocks.DARK_OAK_WALL_FRAME;
            case MANGROVE -> MEOBlocks.MANGROVE_WALL_FRAME;
            case CHERRY -> MEOBlocks.CHERRY_WALL_FRAME;
            case PALE_OAK -> MEOBlocks.PALE_OAK_WALL_FRAME;
            case CRIMSON -> MEOBlocks.CRIMSON_WALL_FRAME;
            case WARPED -> MEOBlocks.WARPED_WALL_FRAME;
        };
    }
    private static Item woodChipFor(MEOClassifiers.Logs logs) {
        return switch (logs) {
            case OAK -> MEOItems.OAK_WOOD_CHIP;
            case SPRUCE -> MEOItems.SPRUCE_WOOD_CHIP;
            case BIRCH -> MEOItems.BIRCH_WOOD_CHIP;
            case JUNGLE -> MEOItems.JUNGLE_WOOD_CHIP;
            case ACACIA -> MEOItems.ACACIA_WOOD_CHIP;
            case DARK_OAK -> MEOItems.DARK_OAK_WOOD_CHIP;
            case MANGROVE -> MEOItems.MANGROVE_WOOD_CHIP;
            case CHERRY -> MEOItems.CHERRY_WOOD_CHIP;
            case PALE_OAK -> MEOItems.PALE_OAK_WOOD_CHIP;
            case CRIMSON -> MEOItems.CRIMSON_WOOD_CHIP;
            case WARPED -> MEOItems.WARPED_WOOD_CHIP;
        };
    }
    private static Item plankFor(MEOClassifiers.Logs logs) {
        return switch (logs) {
            case OAK -> MEOItems.OAK_PLANK;
            case SPRUCE -> MEOItems.SPRUCE_PLANK;
            case BIRCH -> MEOItems.BIRCH_PLANK;
            case JUNGLE -> MEOItems.JUNGLE_PLANK;
            case ACACIA -> MEOItems.ACACIA_PLANK;
            case DARK_OAK -> MEOItems.DARK_OAK_PLANK;
            case MANGROVE -> MEOItems.MANGROVE_PLANK;
            case CHERRY -> MEOItems.CHERRY_PLANK;
            case PALE_OAK -> MEOItems.PALE_OAK_PLANK;
            case CRIMSON -> MEOItems.CRIMSON_PLANK;
            case WARPED -> MEOItems.WARPED_PLANK;
        };
    }
    private static Block roofFrameFor(MEOClassifiers.Logs logs) {
        return switch (logs) {
            case OAK -> MEOBlocks.OAK_ROOF_FRAME;
            case SPRUCE -> MEOBlocks.SPRUCE_ROOF_FRAME;
            case BIRCH -> MEOBlocks.BIRCH_ROOF_FRAME;
            case JUNGLE -> MEOBlocks.JUNGLE_ROOF_FRAME;
            case ACACIA -> MEOBlocks.ACACIA_ROOF_FRAME;
            case DARK_OAK -> MEOBlocks.DARK_OAK_ROOF_FRAME;
            case MANGROVE -> MEOBlocks.MANGROVE_ROOF_FRAME;
            case CHERRY -> MEOBlocks.CHERRY_ROOF_FRAME;
            case PALE_OAK -> MEOBlocks.PALE_OAK_ROOF_FRAME;
            case CRIMSON -> MEOBlocks.CRIMSON_ROOF_FRAME;
            case WARPED -> MEOBlocks.WARPED_ROOF_FRAME;
        };
    }
}

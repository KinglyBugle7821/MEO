package net.numerikal.meo.registry.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.numerikal.meo.block.*;

import java.util.function.Function;

public class MEOBlocks {

    public static final Block WOODEN_CRATE = registerBlockItem(
            MEOBlockItemIds.WOODEN_CRATE,
            CrateBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2.5f, 4f)
                    .sound(SoundType.WOOD)
    );

    public static final Block CHARCOAL_PILE_BASE = registerBlock(
            MEOBlockIds.CHARCOAL_PILE_BASE,
            CharcoalPileBaseBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(2.5f, 4f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block CHARCOAL_PILE = registerBlock(
            MEOBlockIds.CHARCOAL_PILE,
            CharcoalPileBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(2.5f, 4f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block COMPOST_BIN = registerBlockItem(
            MEOBlockItemIds.COMPOST_BIN,
            CompostBinBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(1.5f, 2f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.IGNORE)
    );
    public static final Block WOODEN_BUCKET = registerBlockItem(
            MEOBlockItemIds.WOODEN_BUCKET,
            WoodenBucketBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(1.5f, 2f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block CARPENTER_BENCH_BASE = registerBlockItem(
            MEOBlockItemIds.CARPENTER_BENCH_BASE,
            CarpenterBenchBaseBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(3f, 2f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.IGNORE)
    );

    public static final Block CARPENTER_BENCH = registerBlock(
            MEOBlockIds.CARPENTER_BENCH,
            CarpenterBenchBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(3f, 2f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.IGNORE)
    );

    public static final Block WOVEN_BASKET = registerBlockItem(
            MEOBlockItemIds.WOVEN_BASKET,
            WovenBasketBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block SALT_CRUST = registerBlockItem(
            MEOBlockItemIds.SALT_CRUST,
            SaltCrustBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instabreak()
                    .sound(SoundType.SAND)
                    .pushReaction(PushReaction.DESTROY)
                    .noCollision()
    );

    public static final Block STONE_BEDDING = registerBlockItem(
            MEOBlockItemIds.STONE_BEDDING,
            StoneBeddingBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instabreak()
                    .sound(SoundType.STONE)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block CLAY_STORAGE_JAR = registerBlockItem(
            MEOBlockItemIds.CLAY_STORAGE_JAR,
            StorageJarBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instabreak()
                    .sound(SoundType.DECORATED_POT_CRACKED)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block DRIED_CLAY_STORAGE_JAR = registerBlockItem(
            MEOBlockItemIds.DRIED_CLAY_STORAGE_JAR,
            DriedPotteryBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block UNFIRED_CLAY_STORAGE_JAR = registerBlockItem(
            MEOBlockItemIds.UNFIRED_CLAY_STORAGE_JAR,
            properties -> new UnfiredPotteryBlock(properties, DRIED_CLAY_STORAGE_JAR),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
                    .randomTicks()
    );

    public static final Block CLAY_POTTERY_LID = registerBlockItem(
            MEOBlockItemIds.CLAY_POTTERY_LID,
            PotteryLidBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instabreak()
                    .sound(SoundType.DECORATED_POT_CRACKED)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block DRIED_CLAY_POTTERY_LID = registerBlockItem(
            MEOBlockItemIds.DRIED_CLAY_POTTERY_LID,
            DriedPotteryBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block UNFIRED_CLAY_POTTERY_LID = registerBlockItem(
            MEOBlockItemIds.UNFIRED_CLAY_POTTERY_LID,
            properties -> new UnfiredPotteryBlock(properties, DRIED_CLAY_POTTERY_LID),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
                    .randomTicks()
    );
    public static final Block CLAY_BOWL = registerBlockItem(
            MEOBlockItemIds.CLAY_BOWL,
            BowlBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instabreak()
                    .sound(SoundType.DECORATED_POT_CRACKED)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block DRIED_CLAY_BOWL = registerBlockItem(
            MEOBlockItemIds.DRIED_CLAY_BOWL,
            DriedPotteryBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block UNFIRED_CLAY_BOWL = registerBlockItem(
            MEOBlockItemIds.UNFIRED_CLAY_BOWL,
            properties -> new UnfiredPotteryBlock(properties, DRIED_CLAY_BOWL),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
                    .randomTicks()
    );
    public static final Block CLAY_JUG = registerBlockItem(
            MEOBlockItemIds.CLAY_JUG,
            JugBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instabreak()
                    .sound(SoundType.DECORATED_POT_CRACKED)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block DRIED_CLAY_JUG = registerBlockItem(
            MEOBlockItemIds.DRIED_CLAY_JUG,
            DriedPotteryBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block UNFIRED_CLAY_JUG = registerBlockItem(
            MEOBlockItemIds.UNFIRED_CLAY_JUG,
            properties -> new UnfiredPotteryBlock(properties, DRIED_CLAY_JUG),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
                    .randomTicks()
    );
    public static final Block CLAY_COOKING_POT = registerBlockItem(
            MEOBlockItemIds.CLAY_COOKING_POT,
            CookingPotBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instabreak()
                    .sound(SoundType.DECORATED_POT_CRACKED)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block DRIED_CLAY_COOKING_POT = registerBlockItem(
            MEOBlockItemIds.DRIED_CLAY_COOKING_POT,
            DriedPotteryBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block UNFIRED_CLAY_COOKING_POT = registerBlockItem(
            MEOBlockItemIds.UNFIRED_CLAY_COOKING_POT,
            properties -> new UnfiredPotteryBlock(properties, DRIED_CLAY_COOKING_POT),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CLAY)
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
                    .randomTicks()
    );
    public static final Block CLAY_TABLE_BASE = registerBlockItem(
            MEOBlockItemIds.CLAY_TABLE_BASE,
            ClayTableBaseBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .instabreak()
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block CLAY_TABLE = registerBlock(
            MEOBlockIds.CLAY_TABLE,
            ClayTableBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(3.0f, 2f)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block THATCH_BEDROLL = registerBlockItem(
            MEOBlockItemIds.THATCH_BEDROLL,
            ThatchBedrollBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block ROPE = registerBlockItem(
            MEOBlockItemIds.ROPE,
            RopeBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
                    .dynamicShape()
    );
    public static final Block THATCH = registerBlockItem(
            MEOBlockItemIds.THATCH,
            ThatchBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.5f, 1.5f)
                    .sound(SoundType.CROP)
                    .randomTicks()
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block WILD_CARROT = registerBlockItem(
            MEOBlockItemIds.WILD_CARROT,
            WildCarrotBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_POTATO = registerBlockItem(
            MEOBlockItemIds.WILD_POTATO,
            WildPotatoBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block OAT = registerBlock(
            MEOBlockItemIds.OAT_CROP.block(),
            CropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(state -> state.getValue(CropBlock.AGE) >= 6 ? MapColor.COLOR_YELLOW : MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_OAT = registerBlockItem(
            MEOBlockItemIds.WILD_OAT,
            WildCropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(state -> state.getValue(CropBlock.AGE) >= 6 ? MapColor.COLOR_YELLOW : MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block LENTIL = registerBlock(
            MEOBlockItemIds.LENTIL_CROP.block(),
            CropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(state -> state.getValue(CropBlock.AGE) >= 6 ? MapColor.COLOR_YELLOW : MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_LENTIL = registerBlockItem(
            MEOBlockItemIds.WILD_LENTIL,
            WildCropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(state -> state.getValue(CropBlock.AGE) >= 6 ? MapColor.COLOR_YELLOW : MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block TOMATO = registerBlock(
            MEOBlockItemIds.TOMATO_CROP.block(),
            CropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_TOMATO = registerBlockItem(
            MEOBlockItemIds.WILD_TOMATO,
            WildCropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block CABBAGE = registerBlock(
            MEOBlockItemIds.CABBAGE_CROP.block(),
            CropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_CABBAGE = registerBlockItem(
            MEOBlockItemIds.WILD_CABBAGE,
            WildCropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block ONION = registerBlockItem(
            MEOBlockItemIds.ONION_CROP,
            CropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_ONION = registerBlockItem(
            MEOBlockItemIds.WILD_ONION,
            WildCropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block GINGER = registerBlockItem(
            MEOBlockItemIds.GINGER_CROP,
            CropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block WILD_GINGER = registerBlockItem(
            MEOBlockItemIds.WILD_GINGER,
            WildCropBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block YARROW = registerBlockItem(
            MEOBlockItemIds.YARROW,
            properties -> new FlowerBlock(MobEffects.REGENERATION, 10, properties),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY));
    public static final Block CHAMOMILE = registerBlockItem(
            MEOBlockItemIds.CHAMOMILE,
            properties -> new FlowerBlock(MobEffects.HASTE, 5, properties),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY));
    public static final Block MINT = registerBlockItem(
            MEOBlockItemIds.MINT,
            properties -> new FlowerBlock(MobEffects.LUCK, 3, properties),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY));
    public static final Block SAGE = registerBlockItem(
            MEOBlockItemIds.SAGE,
            properties -> new FlowerBlock(MobEffects.REGENERATION, 6, properties),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY));

    public static final Block REED = registerBlockItem(
            MEOBlockItemIds.REED,
            ReedBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block TALL_REED = registerBlockItem(
            MEOBlockItemIds.TALL_REED,
            TallReedBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block LOOSE_STONE = registerBlockItem(
            MEOBlockItemIds.LOOSE_STONE,
            FallenFeatureBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instabreak()
                    .sound(SoundType.STONE)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block FLINT_NODULE = registerBlockItem(
            MEOBlockItemIds.FLINT_NODULE,
            FallenFeatureBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instabreak()
                    .sound(SoundType.STONE)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block FALLEN_BRANCH = registerBlockItem(
            MEOBlockItemIds.FALLEN_BRANCH,
            FallenFeatureBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instabreak()
                    .sound(SoundType.WOOD)
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block LOOSE_DIRT = registerBlockItem(
            MEOBlockItemIds.LOOSE_DIRT,
            LooseBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .strength(1.5f, 0.5f)
                    .sound(SoundType.GRAVEL)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block CAMPFIRE_BASE = registerBlockItem(
            MEOBlockItemIds.CAMPFIRE_BASE,
            CampfireBaseBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instabreak()
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.DESTROY)
    );
    public static final Block CAMPFIRE = registerBlock(
            MEOBlockIds.CAMPFIRE,
            CampfireBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instabreak()
                    .sound(SoundType.WOOD)
                    .lightLevel(CampfireBlock::getLightEmission)
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block GRASS_SHEAF = registerBlockItem(
            MEOBlockItemIds.GRASS_SHEAF,
            GrassSheafBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block DRYING_TRAY = registerBlockItem(
            MEOBlockItemIds.DRYING_TRAY,
            DryingTrayBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instabreak()
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)
    );

    public static final Block BREAKING_STONE = registerBlockItem(
            MEOBlockItemIds.BREAKING_STONE,
            BreakingStoneBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(7.0F, 6.0F)
    );
    public static final Block BREAKING_DEEPSLATE = registerBlockItem(
            MEOBlockItemIds.BREAKING_DEEPSLATE,
            BreakingStoneBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(9.0F, 6.0F)
    );

    public static final Block OAK_STUMP = registerBlockItem(
            MEOBlockItemIds.OAK_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block SPRUCE_STUMP = registerBlockItem(
            MEOBlockItemIds.SPRUCE_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BIRCH_STUMP = registerBlockItem(
            MEOBlockItemIds.BIRCH_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block JUNGLE_STUMP = registerBlockItem(
            MEOBlockItemIds.JUNGLE_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block ACACIA_STUMP = registerBlockItem(
            MEOBlockItemIds.ACACIA_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block DARK_OAK_STUMP = registerBlockItem(
            MEOBlockItemIds.DARK_OAK_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block MANGROVE_STUMP = registerBlockItem(
            MEOBlockItemIds.MANGROVE_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block CHERRY_STUMP = registerBlockItem(
            MEOBlockItemIds.CHERRY_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block PALE_OAK_STUMP = registerBlockItem(
            MEOBlockItemIds.PALE_OAK_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block WARPED_STUMP = registerBlockItem(
            MEOBlockItemIds.WARPED_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block CRIMSON_STUMP = registerBlockItem(
            MEOBlockItemIds.CRIMSON_STUMP,
            StumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.BLOCK)
    );

    public static final Block BREAKING_OAK_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_OAK_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_SPRUCE_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_SPRUCE_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_BIRCH_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_BIRCH_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_JUNGLE_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_JUNGLE_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_ACACIA_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_ACACIA_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_DARK_OAK_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_DARK_OAK_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_MANGROVE_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_MANGROVE_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_CHERRY_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_CHERRY_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_PALE_OAK_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_PALE_OAK_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD).ignitedByLava()
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_WARPED_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_WARPED_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.BLOCK)
    );
    public static final Block BREAKING_CRIMSON_STUMP = registerBlockItem(
            MEOBlockItemIds.BREAKING_CRIMSON_STUMP,
            BreakingStumpBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(55, 5)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.BLOCK)
    );

    public static final Block BREAKING_OAK_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_OAK_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_SPRUCE_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_SPRUCE_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_BIRCH_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_BIRCH_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_JUNGLE_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_JUNGLE_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_ACACIA_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_ACACIA_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_DARK_OAK_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_DARK_OAK_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_MANGROVE_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_MANGROVE_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_CHERRY_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_CHERRY_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_PALE_OAK_LOG = registerBlockItem(
            MEOBlockItemIds.BREAKING_PALE_OAK_LOG,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );
    public static final Block BREAKING_WARPED_STEM = registerBlockItem(
            MEOBlockItemIds.BREAKING_WARPED_STEM,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD)
    );
    public static final Block BREAKING_CRIMSON_STEM = registerBlockItem(
            MEOBlockItemIds.BREAKING_CRIMSON_STEM,
            BreakingLogBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD)
    );

    public static final Block OAK_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.OAK_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block SPRUCE_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.SPRUCE_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PODZOL)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block BIRCH_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.BIRCH_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block JUNGLE_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.JUNGLE_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block ACACIA_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.ACACIA_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block DARK_OAK_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.DARK_OAK_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block MANGROVE_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.MANGROVE_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block CHERRY_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.CHERRY_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block PALE_OAK_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.PALE_OAK_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block CRIMSON_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.CRIMSON_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.NETHER_WOOD)
    );

    public static final Block WARPED_ROOF_FRAME = registerBlockItem(
            MEOBlockItemIds.WARPED_ROOF_FRAME,
            RoofFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WARPED_STEM)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.NETHER_WOOD)
    );

    public static final Block OAK_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.OAK_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block SPRUCE_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.SPRUCE_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PODZOL)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block BIRCH_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.BIRCH_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block JUNGLE_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.JUNGLE_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block ACACIA_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.ACACIA_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block DARK_OAK_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.DARK_OAK_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block MANGROVE_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.MANGROVE_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block CHERRY_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.CHERRY_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block PALE_OAK_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.PALE_OAK_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.QUARTZ)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.WOOD).ignitedByLava()
    );

    public static final Block CRIMSON_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.CRIMSON_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_STEM)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.NETHER_WOOD)
    );

    public static final Block WARPED_WALL_FRAME = registerBlockItem(
            MEOBlockItemIds.WARPED_WALL_FRAME,
            WallFrameBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WARPED_STEM)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(6, 2)
                    .sound(SoundType.NETHER_WOOD)
    );

    //registers block and its item counterpart
    private static Block registerBlockItem(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = registerBlock(id.block(), blockFactory, properties);

        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    //registers block, without its item counterpart
    private static Block registerBlock(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void initialize(){}
}

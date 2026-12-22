package net.numerikal.meo.data;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.numerikal.meo.MEO;

public class MEOTags {
    public class Items {
        public static final TagKey<Item> BROWN_MATERIALS = TagKey.create(Registries.ITEM, MEO.id("brown_materials"));
        public static final TagKey<Item> GREEN_MATERIALS = TagKey.create(Registries.ITEM, MEO.id("green_materials"));

        public static final TagKey<Item> WOVEN_CLOTHS = TagKey.create(Registries.ITEM, MEO.id("woven_cloths"));
        public static final TagKey<Item> YARNS = TagKey.create(Registries.ITEM, MEO.id("yarns"));
        public static final TagKey<Item> ROUGH_WOOLS = TagKey.create(Registries.ITEM, MEO.id("rough_wools"));

        public static final TagKey<Item> SALTS = TagKey.create(Registries.ITEM, MEO.id("salts"));

        public static final TagKey<Item> DRIED_POTTERY = TagKey.create(Registries.ITEM, MEO.id("dried_pottery"));

        public static final TagKey<Item> FOODS_THAT_SPOIL = TagKey.create(Registries.ITEM, MEO.id("foods_that_spoil"));

        public static final TagKey<Item> STUMP_CRAFTING_REQUIRES_SWORD = TagKey.create(Registries.ITEM, MEO.id("stump_craftin_requires_sword"));
        public static final TagKey<Item> STUMP_CRAFTING_REQUIRES_AXE = TagKey.create(Registries.ITEM, MEO.id("stump_craftin_requires_axe"));
        public static final TagKey<Item> STUMP_CRAFTING_REQUIRES_PICKAXE = TagKey.create(Registries.ITEM, MEO.id("stump_craftin_requires_pickaxe"));
        public static final TagKey<Item> STUMP_CRAFTING_REQUIRES_SHOVEL = TagKey.create(Registries.ITEM, MEO.id("stump_craftin_requires_shovel"));

        public static final TagKey<Item> CAMPFIRE_FUELS = TagKey.create(Registries.ITEM, MEO.id("campfire_fuels"));
        public static final TagKey<Item> LOG_BARKS = TagKey.create(Registries.ITEM, MEO.id("log_barks"));
        public static final TagKey<Item> WOOD_CHIPS = TagKey.create(Registries.ITEM, MEO.id("wood_chips"));
        public static final TagKey<Item> PLANKS = TagKey.create(Registries.ITEM, MEO.id("planks"));

        public static final TagKey<Item> RAW_FOOD = TagKey.create(Registries.ITEM, MEO.id("raw_food"));
        public static final TagKey<Item> DRIED_FOOD = TagKey.create(Registries.ITEM, MEO.id("dried_food"));

        public static final TagKey<Item> REPAIRS_FLINT_TOOL = TagKey.create(Registries.ITEM, MEO.id("repairs_flint_tool"));
        public static final TagKey<Item> STEEL_MATERIAL = TagKey.create(Registries.ITEM, MEO.id("repairs_steel_tool"));

        public static final TagKey<Item> WOOD_LEVEL_AXE = TagKey.create(Registries.ITEM, MEO.id("wood_level_axe"));
        public static final TagKey<Item> COPPER_LEVEL_AXE = TagKey.create(Registries.ITEM, MEO.id("copper_level_axe"));
        public static final TagKey<Item> IRON_LEVEL_AXE = TagKey.create(Registries.ITEM, MEO.id("iron_level_axe"));
        public static final TagKey<Item> DIAMOND_LEVEL_AXE = TagKey.create(Registries.ITEM, MEO.id("diamond_level_axe"));

        public static final TagKey<Item> WOOD_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MEO.id("wood_level_pickaxe"));
        public static final TagKey<Item> COPPER_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MEO.id("copper_level_pickaxe"));
        public static final TagKey<Item> IRON_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MEO.id("iron_level_pickaxe"));
        public static final TagKey<Item> DIAMOND_LEVEL_PICKAXE = TagKey.create(Registries.ITEM, MEO.id("diamond_level_pickaxe"));

        public static final TagKey<Item> CAP = TagKey.create(Registries.ITEM, MEO.id("cap"));
        public static final TagKey<Item> TUNIC = TagKey.create(Registries.ITEM, MEO.id("tunic"));
        public static final TagKey<Item> PANTS = TagKey.create(Registries.ITEM, MEO.id("pants"));
        public static final TagKey<Item> BOOTS = TagKey.create(Registries.ITEM, MEO.id("boots"));
    }
    public class Blocks {
        public static final TagKey<Block> HAS_SOMETHING_TO_DO_WITH_WOODEN_MESH = TagKey.create(Registries.BLOCK, MEO.id("has_something_to_do_with_wooden_mesh"));

        public static final TagKey<Block> ROOF_FRAMES = TagKey.create(Registries.BLOCK, MEO.id("roof_frames"));

        public static final TagKey<Block> UNFIRED_POTTERY = TagKey.create(Registries.BLOCK, MEO.id("unfired_pottery"));
        public static final TagKey<Block> DRIED_POTTERY = TagKey.create(Registries.BLOCK, MEO.id("dried_pottery"));

        public static final TagKey<Block> FERTILE_SOILS = TagKey.create(Registries.BLOCK, MEO.id("fertile_soils"));

        public static final TagKey<Block> PROCESSED_WOOD_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("wood_blocks"));
        public static final TagKey<Block> STONE_ORES = TagKey.create(Registries.BLOCK, MEO.id("stone_ores"));
        public static final TagKey<Block> DEEPSLATE_ORES = TagKey.create(Registries.BLOCK, MEO.id("deepslate_ores"));
        public static final TagKey<Block> NETHER_ORES = TagKey.create(Registries.BLOCK, MEO.id("nether_ores"));

        public static final TagKey<Block> STUMPS = TagKey.create(Registries.BLOCK, MEO.id("stumps"));
        public static final TagKey<Block> BREAKING_STUMPS = TagKey.create(Registries.BLOCK, MEO.id("breaking_stumps"));

        public static final TagKey<Block> BREAKING_LOGS = TagKey.create(Registries.BLOCK, MEO.id("breaking_logs"));

        public static final TagKey<Block> DIRTY_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("dirty_blocks"));
        public static final TagKey<Block> FRAGILE_STONE_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("fragile_stone_blocks"));
        public static final TagKey<Block> STONE_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("stone_blocks"));
        public static final TagKey<Block> STURDY_STONE_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("sturdy_stone_blocks"));
        public static final TagKey<Block> TOUGH_STONE_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("tough_stone_blocks"));
        public static final TagKey<Block> TOXIC_BLOCKS = TagKey.create(Registries.BLOCK, MEO.id("toxic_blocks"));
    }
}

package net.numerikal.meo.registry.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.ColorCollection;
import net.numerikal.meo.MEO;

public class MEOItemIds {
    public static final ResourceKey<Item> OAK_LOG_ITEM = create("oak_log_item");
    public static final ResourceKey<Item> SPRUCE_LOG_ITEM = create("spruce_log_item");
    public static final ResourceKey<Item> BIRCH_LOG_ITEM = create("birch_log_item");
    public static final ResourceKey<Item> JUNGLE_LOG_ITEM = create("jungle_log_item");
    public static final ResourceKey<Item> ACACIA_LOG_ITEM = create("acacia_log_item");
    public static final ResourceKey<Item> DARK_OAK_LOG_ITEM = create("dark_oak_log_item");
    public static final ResourceKey<Item> MANGROVE_LOG_ITEM = create("mangrove_log_item");
    public static final ResourceKey<Item> CHERRY_LOG_ITEM = create("cherry_log_item");
    public static final ResourceKey<Item> PALE_OAK_LOG_ITEM = create("pale_oak_log_item");
    public static final ResourceKey<Item> CRIMSON_LOG_ITEM = create("crimson_log_item");
    public static final ResourceKey<Item> WARPED_LOG_ITEM = create("warped_log_item");

    public static final ResourceKey<Item> FLOUR = create("flour");
    public static final ResourceKey<Item> DOUGH = create("dough");

    public static final ResourceKey<Item> COMPOST = create("compost");

    public static final ResourceKey<Item> FUR_CLOAK = create("fur_cloak");
    public static final ResourceKey<Item> FRAME_LOOM =  create("frame_loom");

    public static final ColorCollection<ResourceKey<Item>> ROUGH_WOOL = MEOItemIds.createSimpleColored("rough_wool");
    public static final ColorCollection<ResourceKey<Item>> YARN = MEOItemIds.createSimpleColored("yarn");
    public static final ColorCollection<ResourceKey<Item>> WOVEN_CLOTH = MEOItemIds.createSimpleColored("woven_cloth");

    public static final ResourceKey<Item> WOODEN_MESH = create("wooden_mesh");

    public static final ResourceKey<Item> DRIED_BEEF = create("dried_beef");
    public static final ResourceKey<Item> DRIED_PORKCHOP = create("dried_porkchop");
    public static final ResourceKey<Item> DRIED_CHICKEN = create("dried_chicken");
    public static final ResourceKey<Item> DRIED_COD = create("dried_cod");
    public static final ResourceKey<Item> DRIED_SALMON = create("dried_salmon");
    public static final ResourceKey<Item> DRIED_MUTTON = create("dried_mutton");
    public static final ResourceKey<Item> DRIED_RABBIT = create("dried_rabbit");

    public static final ResourceKey<Item> SMOKED_BEEF = create("smoked_beef");
    public static final ResourceKey<Item> SMOKED_PORKCHOP = create("smoked_porkchop");
    public static final ResourceKey<Item> SMOKED_CHICKEN = create("smoked_chicken");
    public static final ResourceKey<Item> SMOKED_COD = create("smoked_cod");
    public static final ResourceKey<Item> SMOKED_SALMON = create("smoked_salmon");
    public static final ResourceKey<Item> SMOKED_MUTTON = create("smoked_mutton");
    public static final ResourceKey<Item> SMOKED_RABBIT = create("smoked_rabbit");

    public static final ResourceKey<Item> ASH = create("ash");
    public static final ResourceKey<Item> TALLOW = create("tallow");

    public static final ResourceKey<Item> TABLE_SALT = create("table_salt");
    public static final ResourceKey<Item> ROUGH_SALT = create("rough_salt");
    public static final ResourceKey<Item> TINDER_BUNDLE = create("tinder_bundle");

    public static final ResourceKey<Item> OAT = create("oat");
    public static final ResourceKey<Item> LENTILS = create("lentils");
    public static final ResourceKey<Item> TOMATO = create("tomato");
    public static final ResourceKey<Item> CABBAGE = create("cabbage");

    public static final ResourceKey<Item> SUNFLOWER_SEEDS = create("sunflower_seeds");

    public static final ResourceKey<Item> WOODEN_STAKE = create("wooden_stake");

    public static final ResourceKey<Item> REED_BUNDLE = create("reed_bundle");

    public static final ResourceKey<Item> WATER_POUCH = create("water_pouch");

    public static final ResourceKey<Item> BANDAGE = create("bandage");
    public static final ResourceKey<Item> BANDAGE_WITH_HERBAL_POULTICE = create("bandage_with_herbal_poultice");
    public static final ResourceKey<Item> WOODEN_SPLINT = create("wooden_splint");

    public static final ResourceKey<Item> TWINE = create("twine");

    public static final ResourceKey<Item> DRIED_LEATHER = create("dried_leather");
    public static final ResourceKey<Item> LEATHER_STRIP = create("leather_strip");

    public static final ResourceKey<Item> GRANITE_CHUNK = create("granite_chunk");
    public static final ResourceKey<Item> ANDESITE_CHUNK = create("andesite_chunk");
    public static final ResourceKey<Item> DIORITE_CHUNK = create("diorite_chunk");
    public static final ResourceKey<Item> DRIPSTONE_CHUNK = create("dripstone_chunk");
    public static final ResourceKey<Item> SULFUR_CHUNK = create("sulfur_chunk");
    public static final ResourceKey<Item> CINNABAR_CHUNK = create("cinnabar_chunk");
    public static final ResourceKey<Item> OBSIDIAN_SHARD = create("obsidian_shard");
    public static final ResourceKey<Item> TUFF_CHUNK = create("tuff_chunk");
    public static final ResourceKey<Item> CALCITE_CHUNK = create("calcite_chunk");
    public static final ResourceKey<Item> SANDSTONE_CHUNK = create("sandstone_chunk");
    public static final ResourceKey<Item> RED_SANDSTONE_CHUNK = create("red_sandstone_chunk");
    public static final ResourceKey<Item> NETHERRACK_CHUNK = create("netherrack_chunk");
    public static final ResourceKey<Item> BLACKSTONE_CHUNK = create("blackstone_chunk");
    public static final ResourceKey<Item> BASALT_CHUNK = create("basalt_chunk");
    public static final ResourceKey<Item> END_STONE_CHUNK = create("end_stone_chunk");

    public static final ResourceKey<Item> PEBBLE = create("pebble");
    public static final ResourceKey<Item> ROCK = create("rock");

    public static final ResourceKey<Item> CLAY_CLUMP = create("clay_clump");
    public static final ResourceKey<Item> DIRT_CLUMP = create("dirt_clump");
    public static final ResourceKey<Item> GRAVEL_CLUMP = create("gravel_clump");
    public static final ResourceKey<Item> MUD_CLUMP = create("mud_clump");
    public static final ResourceKey<Item> SAND_CLUMP = create("sand_clump");
    public static final ResourceKey<Item> RED_SAND_CLUMP = create("red_sand_clump");
    public static final ResourceKey<Item> SOUL_CLUMP = create("soul_clump");

    public static final ResourceKey<Item> DRIED_GRASS_SHEAF = create("dried_grass_sheaf");

    public static final ResourceKey<Item> OAK_BARK = create("oak_bark");
    public static final ResourceKey<Item> SPRUCE_BARK = create("spruce_bark");
    public static final ResourceKey<Item> BIRCH_BARK = create("birch_bark");
    public static final ResourceKey<Item> JUNGLE_BARK = create("jungle_bark");
    public static final ResourceKey<Item> ACACIA_BARK = create("acacia_bark");
    public static final ResourceKey<Item> DARK_OAK_BARK = create("dark_oak_bark");
    public static final ResourceKey<Item> MANGROVE_BARK = create("mangrove_bark");
    public static final ResourceKey<Item> CHERRY_BARK = create("cherry_bark");
    public static final ResourceKey<Item> PALE_OAK_BARK = create("pale_oak_bark");
    public static final ResourceKey<Item> CRIMSON_BARK = create("crimson_bark");
    public static final ResourceKey<Item> WARPED_BARK = create("warped_bark");

    public static final ResourceKey<Item> OAK_WOOD_CHIP = create("oak_wood_chip");
    public static final ResourceKey<Item> SPRUCE_WOOD_CHIP = create("spruce_wood_chip");
    public static final ResourceKey<Item> BIRCH_WOOD_CHIP = create("birch_wood_chip");
    public static final ResourceKey<Item> JUNGLE_WOOD_CHIP = create("jungle_wood_chip");
    public static final ResourceKey<Item> ACACIA_WOOD_CHIP = create("acacia_wood_chip");
    public static final ResourceKey<Item> DARK_OAK_WOOD_CHIP = create("dark_oak_wood_chip");
    public static final ResourceKey<Item> MANGROVE_WOOD_CHIP = create("mangrove_wood_chip");
    public static final ResourceKey<Item> CHERRY_WOOD_CHIP = create("cherry_wood_chip");
    public static final ResourceKey<Item> PALE_OAK_WOOD_CHIP = create("pale_oak_wood_chip");
    public static final ResourceKey<Item> CRIMSON_WOOD_CHIP = create("crimson_wood_chip");
    public static final ResourceKey<Item> WARPED_WOOD_CHIP = create("warped_wood_chip");

    public static final ResourceKey<Item> OAK_PLANK = create("oak_plank");
    public static final ResourceKey<Item> SPRUCE_PLANK = create("spruce_plank");
    public static final ResourceKey<Item> BIRCH_PLANK = create("birch_plank");
    public static final ResourceKey<Item> JUNGLE_PLANK = create("jungle_plank");
    public static final ResourceKey<Item> ACACIA_PLANK = create("acacia_plank");
    public static final ResourceKey<Item> DARK_OAK_PLANK = create("dark_oak_plank");
    public static final ResourceKey<Item> MANGROVE_PLANK = create("mangrove_plank");
    public static final ResourceKey<Item> CHERRY_PLANK = create("cherry_plank");
    public static final ResourceKey<Item> PALE_OAK_PLANK = create("pale_oak_plank");
    public static final ResourceKey<Item> CRIMSON_PLANK = create("crimson_plank");
    public static final ResourceKey<Item> WARPED_PLANK = create("warped_plank");

    public static final ResourceKey<Item> STEEL_INGOT = create("steel_ingot");

    public static final ResourceKey<Item> FLINT_FLAKE = create("flint_flake");
    public static final ResourceKey<Item> FLINT_SCRAPER = create("flint_scraper");

    public static final ResourceKey<Item> FLINT_HATCHET_HEAD = create("flint_hatchet_head");
    public static final ResourceKey<Item> FLINT_PICK_HEAD = create("flint_pick_head");
    public static final ResourceKey<Item> FLINT_SPADE_HEAD = create("flint_spade_head");
    public static final ResourceKey<Item> FLINT_HOE_HEAD = create("flint_hoe_head");
    public static final ResourceKey<Item> FLINT_KNIFE_HEAD = create("flint_knife_head");
    public static final ResourceKey<Item> FLINT_SPEAR_HEAD = create("flint_spear_head");
    public static final ResourceKey<Item> FLINT_ARROWHEAD = create("flint_arrowhead");

    public static final ResourceKey<Item> FLINT_HATCHET = create("flint_hatchet");
    public static final ResourceKey<Item> FLINT_PICK = create("flint_pick");
    public static final ResourceKey<Item> FLINT_SPADE = create("flint_spade");
    public static final ResourceKey<Item> FLINT_HOE = create("flint_hoe");
    public static final ResourceKey<Item> FLINT_KNIFE = create("flint_knife");
    public static final ResourceKey<Item> FLINT_SPEAR = create("flint_spear");

    public static final ResourceKey<Item> STEEL_SWORD = create("steel_sword");
    public static final ResourceKey<Item> STEEL_SPEAR = create("steel_spear");
    public static final ResourceKey<Item> STEEL_PICKAXE = create("steel_pickaxe");
    public static final ResourceKey<Item> STEEL_AXE = create("steel_axe");
    public static final ResourceKey<Item> STEEL_SHOVEL = create("steel_shovel");
    public static final ResourceKey<Item> STEEL_HOE = create("steel_hoe");

    public static final ResourceKey<Item> STEEL_HELMET = create("steel_helmet");
    public static final ResourceKey<Item> STEEL_CHESTPLATE = create("steel_chestplate");
    public static final ResourceKey<Item> STEEL_LEGGINGS = create("steel_leggings");
    public static final ResourceKey<Item> STEEL_BOOTS = create("steel_boots");

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, MEO.id(name));
    }
    private static ColorCollection<ResourceKey<Item>> createSimpleColored(String baseName) {
        return ColorCollection.prefixWithColor(ColorCollection.create(baseName)).map(MEOItemIds::create);
    }
}

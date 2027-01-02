package net.numerikal.meo.registry.items;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;
import net.numerikal.meo.MEO;
import net.numerikal.meo.data.MEOArmorMaterial;
import net.numerikal.meo.data.MEOToolMaterials;
import net.numerikal.meo.item.*;
import net.numerikal.meo.registry.block.MEOBlockItemIds;
import net.numerikal.meo.registry.block.MEOBlocks;
import net.numerikal.meo.registry.misc.MEOComponents;
import net.numerikal.meo.util.WaterQuality;

import java.util.function.Function;

public class MEOItems {
    public static final Item OAK_LOG_ITEM = register(MEOItemIds.OAK_LOG_ITEM, properties -> new LogItem(properties, Blocks.OAK_LOG), new Item.Properties());
    public static final Item SPRUCE_LOG_ITEM = register(MEOItemIds.SPRUCE_LOG_ITEM, properties -> new LogItem(properties, Blocks.SPRUCE_LOG), new Item.Properties());
    public static final Item BIRCH_LOG_ITEM = register(MEOItemIds.BIRCH_LOG_ITEM, properties -> new LogItem(properties, Blocks.BIRCH_LOG), new Item.Properties());
    public static final Item JUNGLE_LOG_ITEM = register(MEOItemIds.JUNGLE_LOG_ITEM, properties -> new LogItem(properties, Blocks.JUNGLE_LOG), new Item.Properties());
    public static final Item ACACIA_LOG_ITEM = register(MEOItemIds.ACACIA_LOG_ITEM, properties -> new LogItem(properties, Blocks.ACACIA_LOG), new Item.Properties());
    public static final Item DARK_OAK_LOG_ITEM = register(MEOItemIds.DARK_OAK_LOG_ITEM, properties -> new LogItem(properties, Blocks.DARK_OAK_LOG), new Item.Properties());
    public static final Item MANGROVE_LOG_ITEM = register(MEOItemIds.MANGROVE_LOG_ITEM, properties -> new LogItem(properties, Blocks.MANGROVE_LOG), new Item.Properties());
    public static final Item CHERRY_LOG_ITEM = register(MEOItemIds.CHERRY_LOG_ITEM, properties -> new LogItem(properties, Blocks.CHERRY_LOG), new Item.Properties());
    public static final Item PALE_OAK_LOG_ITEM = register(MEOItemIds.PALE_OAK_LOG_ITEM, properties -> new LogItem(properties, Blocks.PALE_OAK_LOG), new Item.Properties());
    public static final Item CRIMSON_LOG_ITEM = register(MEOItemIds.CRIMSON_LOG_ITEM, properties -> new LogItem(properties, Blocks.CRIMSON_STEM), new Item.Properties());
    public static final Item WARPED_LOG_ITEM = register(MEOItemIds.WARPED_LOG_ITEM, properties -> new LogItem(properties, Blocks.WARPED_STEM), new Item.Properties());

    public static final Item FLOUR = register(MEOItemIds.FLOUR, Item::new, new Item.Properties());
    public static final Item DOUGH = register(MEOItemIds.DOUGH, Item::new, new Item.Properties());

    public static final Item COMPOST = register(MEOItemIds.COMPOST, BoneMealItem::new, new Item.Properties());

    public static final Item FUR_CLOAK = register(MEOItemIds.FUR_CLOAK, Item::new,
            new Item.Properties().humanoidArmor(MEOArmorMaterial.FUR, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(MEOArmorMaterial.FUR_BASE_DURABILITY)));

    public static final ColorCollection<Item> ROUGH_WOOL = ColorCollection.registerItems(MEOItemIds.ROUGH_WOOL, (id, color) -> MEOItems.register(id, Item::new, new Item.Properties().component(DataComponents.DYE, color)));
    public static final ColorCollection<Item> YARN = ColorCollection.registerItems(MEOItemIds.YARN, (id, color) -> MEOItems.register(id, Item::new, new Item.Properties().component(DataComponents.DYE, color)));
    public static final ColorCollection<Item> WOVEN_CLOTH = ColorCollection.registerItems(MEOItemIds.WOVEN_CLOTH, (id, color) -> MEOItems.register(id, Item::new, new Item.Properties().component(DataComponents.DYE, color)));

    public static final Item WOODEN_MESH = register(MEOItemIds.WOODEN_MESH, WoodenMeshItem::new, new Item.Properties());
    public static final Item FRAME_LOOM = register(MEOItemIds.FRAME_LOOM, FrameLoomItem::new, new Item.Properties());

    public static final Item SMOKED_BEEF = register(MEOItemIds.SMOKED_BEEF, Item::new, new Item.Properties().food(MEOFoods.SMOKED_BEEF));
    public static final Item SMOKED_PORKCHOP = register(MEOItemIds.SMOKED_PORKCHOP, Item::new, new Item.Properties().food(MEOFoods.SMOKED_PORKCHOP));
    public static final Item SMOKED_CHICKEN = register(MEOItemIds.SMOKED_CHICKEN, Item::new, new Item.Properties().food(MEOFoods.SMOKED_CHICKEN));
    public static final Item SMOKED_COD = register(MEOItemIds.SMOKED_COD, Item::new, new Item.Properties().food(MEOFoods.SMOKED_COD));
    public static final Item SMOKED_SALMON = register(MEOItemIds.SMOKED_SALMON, Item::new, new Item.Properties().food(MEOFoods.SMOKED_SALMON));
    public static final Item SMOKED_MUTTON = register(MEOItemIds.SMOKED_MUTTON, Item::new, new Item.Properties().food(MEOFoods.SMOKED_MUTTON));
    public static final Item SMOKED_RABBIT = register(MEOItemIds.SMOKED_RABBIT, Item::new, new Item.Properties().food(MEOFoods.SMOKED_RABBIT));

    public static final Item DRIED_BEEF = register(MEOItemIds.DRIED_BEEF, Item::new, new Item.Properties().food(MEOFoods.DRIED_BEEF));
    public static final Item DRIED_PORKCHOP = register(MEOItemIds.DRIED_PORKCHOP, Item::new, new Item.Properties().food(MEOFoods.DRIED_PORKCHOP));
    public static final Item DRIED_CHICKEN = register(MEOItemIds.DRIED_CHICKEN, Item::new, new Item.Properties().food(MEOFoods.DRIED_CHICKEN));
    public static final Item DRIED_COD = register(MEOItemIds.DRIED_COD, Item::new, new Item.Properties().food(MEOFoods.DRIED_COD));
    public static final Item DRIED_SALMON = register(MEOItemIds.DRIED_SALMON, Item::new, new Item.Properties().food(MEOFoods.DRIED_SALMON));
    public static final Item DRIED_MUTTON = register(MEOItemIds.DRIED_MUTTON, Item::new, new Item.Properties().food(MEOFoods.DRIED_MUTTON));
    public static final Item DRIED_RABBIT = register(MEOItemIds.DRIED_RABBIT, Item::new, new Item.Properties().food(MEOFoods.DRIED_RABBIT));

    public static final Item TALLOW = register(MEOItemIds.TALLOW, Item::new, new Item.Properties());
    public static final Item ASH = register(MEOItemIds.ASH, Item::new, new Item.Properties());

    public static final Item ROUGH_SALT = register(MEOItemIds.ROUGH_SALT, Item::new, new Item.Properties());
    public static final Item TABLE_SALT = register(MEOItemIds.TABLE_SALT, Item::new, new Item.Properties());

    public static final Item TINDER_BUNDLE = register(
            MEOItemIds.TINDER_BUNDLE,
            TinderBundleItem::new,
            new Item.Properties()
                    .component(MEOComponents.LIT, false)
                    .component(MEOComponents.FIRE_TIME, 0)
                    .component(DataComponents.CONSUMABLE,
                            Consumable.builder()
                                    .animation(ItemUseAnimation.BOW)
                                    .consumeSeconds(4f)
                                    .hasConsumeParticles(false)
                                    .sound(SoundEvents.CROSSBOW_LOADING_START)
                                    .build())
    );

    public static final Item OAT_SEEDS = register(MEOBlockItemIds.OAT_CROP, createBlockItemWithCustomItemName(MEOBlocks.OAT));
    public static final Item OAT = register(MEOItemIds.OAT, Item::new, new Item.Properties());

    public static final Item LENTIL_SEEDS = register(MEOBlockItemIds.LENTIL_CROP, createBlockItemWithCustomItemName(MEOBlocks.LENTIL));
    public static final Item LENTILS = register(MEOItemIds.LENTILS, Item::new, new Item.Properties());

    public static final Item TOMATO_SEEDS = register(MEOBlockItemIds.TOMATO_CROP, createBlockItemWithCustomItemName(MEOBlocks.TOMATO));
    public static final Item TOMATO = register(MEOItemIds.TOMATO, Item::new, new Item.Properties());

    public static final Item CABBAGE_SEEDS = register(MEOBlockItemIds.CABBAGE_CROP, createBlockItemWithCustomItemName(MEOBlocks.CABBAGE));
    public static final Item CABBAGE = register(MEOItemIds.CABBAGE, Item::new, new Item.Properties());

    public static final Item SUNFLOWER_SEEDS = register(MEOItemIds.SUNFLOWER_SEEDS, Item::new, new Item.Properties());

    public static final Item WOODEN_STAKE = register(MEOItemIds.WOODEN_STAKE, Item::new, new Item.Properties());
    public static final Item FLINT_FLAKE = register(MEOItemIds.FLINT_FLAKE, Item::new, new Item.Properties().axe(MEOToolMaterials.FLINT_TOOL_MATERIAL, 0.0F, -3F));
    public static final Item FLINT_SCRAPER = register(MEOItemIds.FLINT_SCRAPER, Item::new, new Item.Properties());

    public static final Item WATER_POUCH = register(
            MEOItemIds.WATER_POUCH,
            WaterPouchItem::new,
            new Item.Properties()
                    .stacksTo(1)
                    .durability(100)
                    .component(MEOComponents.WATER_AMOUNT, 0f)
                    .component(
                            DataComponents.CONSUMABLE,
                            Consumables.DEFAULT_DRINK
                    ).component(MEOComponents.WATER_QUALITY, WaterQuality.UNKNOWN)
                    .component(MEOComponents.IS_BOILED, false)
    );

    public static final Item BANDAGE = register(
            MEOItemIds.BANDAGE,
            BandageItem::new,
            new Item.Properties()
                    .stacksTo(16));
    public static final Item BANDAGE_WITH_HERBAL_POULTICE = register(
            MEOItemIds.BANDAGE_WITH_HERBAL_POULTICE,
            BandageWithHerbalPoulticeItem::new,
            new Item.Properties()
                    .stacksTo(16));
    public static final Item WOODEN_SPLINT = register(
            MEOItemIds.WOODEN_SPLINT,
            SplintItem::new,
            new Item.Properties()
                    .stacksTo(1));

    public static final Item REED_BUNDLE = register(MEOItemIds.REED_BUNDLE, ReedBundleItem::new, new Item.Properties());

    public static final Item DRIED_LEATHER = register(MEOItemIds.DRIED_LEATHER, Item::new, new Item.Properties());
    public static final Item LEATHER_STRIP = register(MEOItemIds.LEATHER_STRIP, Item::new, new Item.Properties());

    public static final Item GRANITE_CHUNK = register(MEOItemIds.GRANITE_CHUNK, Item::new, new Item.Properties());
    public static final Item ANDESITE_CHUNK = register(MEOItemIds.ANDESITE_CHUNK, Item::new, new Item.Properties());
    public static final Item DIORITE_CHUNK = register(MEOItemIds.DIORITE_CHUNK, Item::new, new Item.Properties());
    public static final Item DRIPSTONE_CHUNK = register(MEOItemIds.DRIPSTONE_CHUNK, Item::new, new Item.Properties());
    public static final Item SULFUR_CHUNK = register(MEOItemIds.SULFUR_CHUNK, Item::new, new Item.Properties());
    public static final Item CINNABAR_CHUNK = register(MEOItemIds.CINNABAR_CHUNK, Item::new, new Item.Properties());
    public static final Item OBSIDIAN_SHARD = register(MEOItemIds.OBSIDIAN_SHARD, Item::new, new Item.Properties());
    public static final Item TUFF_CHUNK = register(MEOItemIds.TUFF_CHUNK, Item::new, new Item.Properties());
    public static final Item CALCITE_CHUNK = register(MEOItemIds.CALCITE_CHUNK, Item::new, new Item.Properties());
    public static final Item SANDSTONE_CHUNK = register(MEOItemIds.SANDSTONE_CHUNK, Item::new, new Item.Properties());
    public static final Item RED_SANDSTONE_CHUNK = register(MEOItemIds.RED_SANDSTONE_CHUNK, Item::new, new Item.Properties());
    public static final Item NETHERRACK_CHUNK = register(MEOItemIds.NETHERRACK_CHUNK, Item::new, new Item.Properties());
    public static final Item BLACKSTONE_CHUNK = register(MEOItemIds.BLACKSTONE_CHUNK, Item::new, new Item.Properties());
    public static final Item BASALT_CHUNK = register(MEOItemIds.BASALT_CHUNK, Item::new, new Item.Properties());
    public static final Item END_STONE_CHUNK = register(MEOItemIds.END_STONE_CHUNK, Item::new, new Item.Properties());

    public static final Item DRIED_GRASS_SHEAF = register(MEOItemIds.DRIED_GRASS_SHEAF, DriedGrassSheafItem::new,
            new Item.Properties().component(
                    DataComponents.CONSUMABLE,
                    Consumable.builder()
                            .sound(SoundEvents.SADDLE_UNEQUIP)
                            .hasConsumeParticles(false)
                            .consumeSeconds(5.0f)
                            .animation(ItemUseAnimation.BRUSH)
                            .build()));

    public static final Item PEBBLE = register(MEOItemIds.PEBBLE, Item::new, new Item.Properties());
    public static final Item ROCK = register(MEOItemIds.ROCK, Item::new, new Item.Properties());

    public static final Item TWINE = register(MEOItemIds.TWINE, Item::new, new Item.Properties());

    public static final Item FLINT_HATCHET_HEAD = register(MEOItemIds.FLINT_HATCHET_HEAD, Item::new, new Item.Properties());
    public static final Item FLINT_PICK_HEAD = register(MEOItemIds.FLINT_PICK_HEAD, Item::new, new Item.Properties());
    public static final Item FLINT_SPADE_HEAD = register(MEOItemIds.FLINT_SPADE_HEAD, Item::new, new Item.Properties());
    public static final Item FLINT_HOE_HEAD = register(MEOItemIds.FLINT_HOE_HEAD, Item::new, new Item.Properties());
    public static final Item FLINT_KNIFE_HEAD = register(MEOItemIds.FLINT_KNIFE_HEAD, Item::new, new Item.Properties());
    public static final Item FLINT_SPEAR_HEAD = register(MEOItemIds.FLINT_SPEAR_HEAD, Item::new, new Item.Properties());
    public static final Item FLINT_ARROWHEAD = register(MEOItemIds.FLINT_ARROWHEAD, Item::new, new Item.Properties());

    public static final Item FLINT_HATCHET = register(MEOItemIds.FLINT_HATCHET, Item::new,
            new Item.Properties().axe(MEOToolMaterials.REINFORCED_FLINT_TOOL_MATERIAL, 1.0f, -3f));
    public static final Item FLINT_PICK = register(MEOItemIds.FLINT_PICK, Item::new,
            new Item.Properties().pickaxe(MEOToolMaterials.REINFORCED_FLINT_TOOL_MATERIAL, 1.0f, -3f));
    public static final Item FLINT_SPADE = register(MEOItemIds.FLINT_SPADE,
            settings -> new ShovelItem(MEOToolMaterials.REINFORCED_FLINT_TOOL_MATERIAL, 1.0f, -3f, settings), new Item.Properties());
    public static final Item FLINT_HOE = register(MEOItemIds.FLINT_HOE,
            settings -> new HoeItem(MEOToolMaterials.REINFORCED_FLINT_TOOL_MATERIAL, 1.0f, -3f, settings), new Item.Properties());
    public static final Item FLINT_KNIFE = register(MEOItemIds.FLINT_KNIFE, Item::new,
            new Item.Properties().sword(MEOToolMaterials.REINFORCED_FLINT_TOOL_MATERIAL, 2.5f, -2.0f));
    public static final Item FLINT_SPEAR = register(MEOItemIds.FLINT_SPEAR, Item::new,
            new Item.Properties().spear(MEOToolMaterials.REINFORCED_FLINT_TOOL_MATERIAL, 0.75F, 0.82F, 0.7F, 4.5F, 13.0F, 9.0F, 5.1F, 13.75F, 4.6F));

    public static final Item STEEL_INGOT = register(MEOItemIds.STEEL_INGOT, Item::new, new Item.Properties());
    public static final Item STEEL_SWORD = register(MEOItemIds.STEEL_SWORD, Item::new,
            new Item.Properties().sword(MEOToolMaterials.STEEL_TOOL_MATERIAL, 3.0f, -2.4f));
    public static final Item STEEL_SPEAR = register(MEOItemIds.STEEL_SPEAR, Item::new,
            new Item.Properties().spear(MEOToolMaterials.STEEL_TOOL_MATERIAL, 1.05F, 1.075F, 0.5F, 3.0F, 10.0F, 6.5F, 5.1F, 10.0F, 4.6F));
    public static final Item STEEL_PICKAXE = register(MEOItemIds.STEEL_PICKAXE, Item::new,
            new Item.Properties().pickaxe(MEOToolMaterials.STEEL_TOOL_MATERIAL, 1.0f, -2.8f));
    public static final Item STEEL_AXE = register(MEOItemIds.STEEL_AXE, Item::new,
            new Item.Properties().axe(MEOToolMaterials.STEEL_TOOL_MATERIAL, 5.0f, -3f));
    public static final Item STEEL_SHOVEL = register(MEOItemIds.STEEL_SHOVEL,
            settings -> new ShovelItem(MEOToolMaterials.STEEL_TOOL_MATERIAL, 1.5F, -3.0F, settings), new Item.Properties());
    public static final Item STEEL_HOE = register(MEOItemIds.STEEL_HOE,
            settings -> new HoeItem(MEOToolMaterials.STEEL_TOOL_MATERIAL, -3.0F, 0F, settings), new Item.Properties());

    public static final Item STEEL_HELMET = register(MEOItemIds.STEEL_HELMET, Item::new,
            new Item.Properties().humanoidArmor(MEOArmorMaterial.STEEL, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(MEOArmorMaterial.STEEL_BASE_DURABILITY)));
    public static final Item STEEL_CHESTPLATE = register(MEOItemIds.STEEL_CHESTPLATE, Item::new,
            new Item.Properties().humanoidArmor(MEOArmorMaterial.STEEL, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(MEOArmorMaterial.STEEL_BASE_DURABILITY)));
    public static final Item STEEL_LEGGINGS = register(MEOItemIds.STEEL_LEGGINGS, Item::new,
            new Item.Properties().humanoidArmor(MEOArmorMaterial.STEEL, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(MEOArmorMaterial.STEEL_BASE_DURABILITY)));
    public static final Item STEEL_BOOTS = register(MEOItemIds.STEEL_BOOTS, Item::new,
            new Item.Properties().humanoidArmor(MEOArmorMaterial.STEEL, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(MEOArmorMaterial.STEEL_BASE_DURABILITY)));

    public static final Item CLAY_CLUMP = register(MEOItemIds.CLAY_CLUMP, Item::new, new Item.Properties());
    public static final Item DIRT_CLUMP = register(MEOItemIds.DIRT_CLUMP, Item::new, new Item.Properties());
    public static final Item GRAVEL_CLUMP = register(MEOItemIds.GRAVEL_CLUMP, Item::new, new Item.Properties());
    public static final Item MUD_CLUMP = register(MEOItemIds.MUD_CLUMP, Item::new, new Item.Properties());
    public static final Item SAND_CLUMP = register(MEOItemIds.SAND_CLUMP, Item::new, new Item.Properties());
    public static final Item RED_SAND_CLUMP = register(MEOItemIds.RED_SAND_CLUMP, Item::new, new Item.Properties());
    public static final Item SOUL_CLUMP = register(MEOItemIds.SOUL_CLUMP, Item::new, new Item.Properties());

    public static final Item OAK_BARK = register(MEOItemIds.OAK_BARK, Item::new, new Item.Properties());
    public static final Item SPRUCE_BARK = register(MEOItemIds.SPRUCE_BARK, Item::new, new Item.Properties());
    public static final Item BIRCH_BARK = register(MEOItemIds.BIRCH_BARK, Item::new, new Item.Properties());
    public static final Item JUNGLE_BARK = register(MEOItemIds.JUNGLE_BARK, Item::new, new Item.Properties());
    public static final Item ACACIA_BARK = register(MEOItemIds.ACACIA_BARK, Item::new, new Item.Properties());
    public static final Item DARK_OAK_BARK = register(MEOItemIds.DARK_OAK_BARK, Item::new, new Item.Properties());
    public static final Item MANGROVE_BARK = register(MEOItemIds.MANGROVE_BARK, Item::new, new Item.Properties());
    public static final Item CHERRY_BARK = register(MEOItemIds.CHERRY_BARK, Item::new, new Item.Properties());
    public static final Item PALE_OAK_BARK = register(MEOItemIds.PALE_OAK_BARK, Item::new, new Item.Properties());
    public static final Item CRIMSON_BARK = register(MEOItemIds.CRIMSON_BARK, Item::new, new Item.Properties());
    public static final Item WARPED_BARK = register(MEOItemIds.WARPED_BARK, Item::new, new Item.Properties());

    public static final Item OAK_WOOD_CHIP = register(MEOItemIds.OAK_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item SPRUCE_WOOD_CHIP = register(MEOItemIds.SPRUCE_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item BIRCH_WOOD_CHIP = register(MEOItemIds.BIRCH_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item JUNGLE_WOOD_CHIP = register(MEOItemIds.JUNGLE_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item ACACIA_WOOD_CHIP = register(MEOItemIds.ACACIA_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item DARK_OAK_WOOD_CHIP = register(MEOItemIds.DARK_OAK_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item MANGROVE_WOOD_CHIP = register(MEOItemIds.MANGROVE_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item CHERRY_WOOD_CHIP = register(MEOItemIds.CHERRY_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item PALE_OAK_WOOD_CHIP = register(MEOItemIds.PALE_OAK_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item CRIMSON_WOOD_CHIP = register(MEOItemIds.CRIMSON_WOOD_CHIP, Item::new, new Item.Properties());
    public static final Item WARPED_WOOD_CHIP = register(MEOItemIds.WARPED_WOOD_CHIP, Item::new, new Item.Properties());

    public static final Item OAK_PLANK = register(MEOItemIds.OAK_PLANK, Item::new, new Item.Properties());
    public static final Item SPRUCE_PLANK = register(MEOItemIds.SPRUCE_PLANK, Item::new, new Item.Properties());
    public static final Item BIRCH_PLANK = register(MEOItemIds.BIRCH_PLANK, Item::new, new Item.Properties());
    public static final Item JUNGLE_PLANK = register(MEOItemIds.JUNGLE_PLANK, Item::new, new Item.Properties());
    public static final Item ACACIA_PLANK = register(MEOItemIds.ACACIA_PLANK, Item::new, new Item.Properties());
    public static final Item DARK_OAK_PLANK = register(MEOItemIds.DARK_OAK_PLANK, Item::new, new Item.Properties());
    public static final Item MANGROVE_PLANK = register(MEOItemIds.MANGROVE_PLANK, Item::new, new Item.Properties());
    public static final Item CHERRY_PLANK = register(MEOItemIds.CHERRY_PLANK, Item::new, new Item.Properties());
    public static final Item PALE_OAK_PLANK = register(MEOItemIds.PALE_OAK_PLANK, Item::new, new Item.Properties());
    public static final Item CRIMSON_PLANK = register(MEOItemIds.CRIMSON_PLANK, Item::new, new Item.Properties());
    public static final Item WARPED_PLANK = register(MEOItemIds.WARPED_PLANK, Item::new, new Item.Properties());

    private static Function<Item.Properties, Item> createBlockItemWithCustomItemName(Block block) {
        return p -> new BlockItem(block, p.useItemDescriptionPrefix());
    }
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {

        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
    private static Item register(BlockItemId id, Function<Item.Properties, Item> itemFactory) {
        return register(id.item(), itemFactory);
    }
    private static Item register(ResourceKey<Item> id, Function<Item.Properties, Item> itemFactory) {
        return register(id, itemFactory, new Item.Properties());
    }
    public static final ResourceKey<CreativeModeTab> MEO_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), MEO.id("meo_creative_tab")
    );
    public static final CreativeModeTab MEO_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(MEOItems.FLINT_FLAKE))
            .title(Component.translatable("creativeTab.meoCreativeTab"))
            .displayItems((params, output) -> {
                output.accept(MEOBlocks.CLAY_TABLE_BASE);

                output.accept(MEOBlocks.DRIED_CLAY_COOKING_POT);
                output.accept(MEOBlocks.UNFIRED_CLAY_COOKING_POT);
                output.accept(MEOBlocks.CLAY_COOKING_POT);

                output.accept(MEOBlocks.DRIED_CLAY_JUG);
                output.accept(MEOBlocks.UNFIRED_CLAY_JUG);
                output.accept(MEOBlocks.CLAY_JUG);

                output.accept(MEOBlocks.DRIED_CLAY_BOWL);
                output.accept(MEOBlocks.UNFIRED_CLAY_BOWL);
                output.accept(MEOBlocks.CLAY_BOWL);

                output.accept(MEOBlocks.DRIED_CLAY_STORAGE_JAR);
                output.accept(MEOBlocks.UNFIRED_CLAY_STORAGE_JAR);
                output.accept(MEOBlocks.CLAY_STORAGE_JAR);

                output.accept(MEOBlocks.DRIED_CLAY_POTTERY_LID);
                output.accept(MEOBlocks.UNFIRED_CLAY_POTTERY_LID);
                output.accept(MEOBlocks.CLAY_POTTERY_LID);

                output.accept(MEOBlocks.STONE_BEDDING);
                output.accept(MEOBlocks.WOODEN_BUCKET);
                output.accept(MEOBlocks.COMPOST_BIN);

                output.accept(MEOItems.COMPOST);

                output.accept(MEOBlocks.SALT_CRUST);
                output.accept(MEOItems.TABLE_SALT);
                output.accept(MEOItems.ROUGH_SALT);

                output.accept(MEOItems.DRIED_BEEF);
                output.accept(MEOItems.DRIED_PORKCHOP);
                output.accept(MEOItems.DRIED_CHICKEN);
                output.accept(MEOItems.DRIED_COD);
                output.accept(MEOItems.DRIED_SALMON);
                output.accept(MEOItems.DRIED_MUTTON);
                output.accept(MEOItems.DRIED_RABBIT);

                output.accept(MEOItems.SMOKED_BEEF);
                output.accept(MEOItems.SMOKED_PORKCHOP);
                output.accept(MEOItems.SMOKED_CHICKEN);
                output.accept(MEOItems.SMOKED_COD);
                output.accept(MEOItems.SMOKED_SALMON);
                output.accept(MEOItems.SMOKED_MUTTON);
                output.accept(MEOItems.SMOKED_RABBIT);

                output.accept(MEOItems.WOODEN_MESH);
                output.accept(MEOItems.FRAME_LOOM);

                output.accept(MEOBlocks.WOODEN_CRATE);

                MEOItems.ROUGH_WOOL.forEach(output::accept);
                MEOItems.YARN.forEach(output::accept);
                MEOItems.WOVEN_CLOTH.forEach(output::accept);

                output.accept(MEOBlocks.WOVEN_BASKET);

                output.accept(MEOItems.ASH);
                output.accept(MEOItems.TALLOW);

                output.accept(MEOItems.FLOUR);
                output.accept(MEOItems.DOUGH);

                output.accept(MEOItems.FUR_CLOAK);

                output.accept(MEOBlocks.CARPENTER_BENCH_BASE);

                output.accept(MEOBlocks.WILD_POTATO);
                output.accept(MEOBlocks.WILD_CARROT);
                output.accept(MEOBlocks.WILD_OAT);
                output.accept(MEOBlocks.WILD_LENTIL);
                output.accept(MEOBlocks.WILD_TOMATO);
                output.accept(MEOBlocks.WILD_CABBAGE);
                output.accept(MEOBlocks.WILD_ONION);
                output.accept(MEOBlocks.WILD_GINGER);

                output.accept(MEOItems.OAT_SEEDS);
                output.accept(MEOItems.OAT);

                output.accept(MEOItems.LENTIL_SEEDS);
                output.accept(MEOItems.LENTILS);

                output.accept(MEOItems.TOMATO_SEEDS);
                output.accept(MEOItems.TOMATO);

                output.accept(MEOItems.CABBAGE_SEEDS);
                output.accept(MEOItems.CABBAGE);

                output.accept(MEOBlocks.ONION);
                output.accept(MEOBlocks.GINGER);

                output.accept(MEOBlocks.YARROW);
                output.accept(MEOBlocks.CHAMOMILE);
                output.accept(MEOBlocks.MINT);
                output.accept(MEOBlocks.SAGE);

                output.accept(MEOItems.SUNFLOWER_SEEDS);

                output.accept(MEOBlocks.REED);
                output.accept(MEOBlocks.TALL_REED);

                output.accept(MEOBlocks.LOOSE_STONE);
                output.accept(MEOBlocks.FLINT_NODULE);
                output.accept(MEOBlocks.FALLEN_BRANCH);
                output.accept(MEOItems.REED_BUNDLE);

                output.accept(MEOItems.WATER_POUCH);

                output.accept(MEOItems.DRIED_LEATHER);
                output.accept(MEOItems.LEATHER_STRIP);

                output.accept(MEOBlocks.CAMPFIRE_BASE);
                output.accept(MEOItems.BANDAGE);
                output.accept(MEOItems.BANDAGE_WITH_HERBAL_POULTICE);
                output.accept(MEOItems.WOODEN_SPLINT);
                output.accept(MEOBlocks.GRASS_SHEAF);
                output.accept(MEOItems.DRIED_GRASS_SHEAF);

                output.accept(MEOBlocks.LOOSE_DIRT);

                output.accept(MEOItems.TWINE);
                output.accept(MEOBlocks.ROPE);
                output.accept(MEOBlocks.THATCH);
                output.accept(MEOBlocks.THATCH_BEDROLL);

                output.accept(MEOItems.CLAY_CLUMP);
                output.accept(MEOItems.DIRT_CLUMP);
                output.accept(MEOItems.GRAVEL_CLUMP);
                output.accept(MEOItems.MUD_CLUMP);
                output.accept(MEOItems.SAND_CLUMP);
                output.accept(MEOItems.RED_SAND_CLUMP);
                output.accept(MEOItems.SOUL_CLUMP);

                output.accept(MEOItems.OAK_LOG_ITEM);
                output.accept(MEOItems.SPRUCE_LOG_ITEM);
                output.accept(MEOItems.BIRCH_LOG_ITEM);
                output.accept(MEOItems.JUNGLE_LOG_ITEM);
                output.accept(MEOItems.ACACIA_LOG_ITEM);
                output.accept(MEOItems.DARK_OAK_LOG_ITEM);
                output.accept(MEOItems.MANGROVE_LOG_ITEM);
                output.accept(MEOItems.CHERRY_LOG_ITEM);
                output.accept(MEOItems.PALE_OAK_LOG_ITEM);
                output.accept(MEOItems.CRIMSON_LOG_ITEM);
                output.accept(MEOItems.WARPED_LOG_ITEM);

                output.accept(MEOItems.OAK_WOOD_CHIP);
                output.accept(MEOItems.SPRUCE_WOOD_CHIP);
                output.accept(MEOItems.BIRCH_WOOD_CHIP);
                output.accept(MEOItems.JUNGLE_WOOD_CHIP);
                output.accept(MEOItems.ACACIA_WOOD_CHIP);
                output.accept(MEOItems.DARK_OAK_WOOD_CHIP);
                output.accept(MEOItems.MANGROVE_WOOD_CHIP);
                output.accept(MEOItems.CHERRY_WOOD_CHIP);
                output.accept(MEOItems.PALE_OAK_WOOD_CHIP);
                output.accept(MEOItems.CRIMSON_WOOD_CHIP);
                output.accept(MEOItems.WARPED_WOOD_CHIP);

                output.accept(MEOItems.OAK_PLANK);
                output.accept(MEOItems.SPRUCE_PLANK);
                output.accept(MEOItems.BIRCH_PLANK);
                output.accept(MEOItems.JUNGLE_PLANK);
                output.accept(MEOItems.ACACIA_PLANK);
                output.accept(MEOItems.DARK_OAK_PLANK);
                output.accept(MEOItems.MANGROVE_PLANK);
                output.accept(MEOItems.CHERRY_PLANK);
                output.accept(MEOItems.PALE_OAK_PLANK);
                output.accept(MEOItems.CRIMSON_PLANK);
                output.accept(MEOItems.WARPED_PLANK);

                output.accept(MEOItems.OAK_BARK);
                output.accept(MEOItems.SPRUCE_BARK);
                output.accept(MEOItems.BIRCH_BARK);
                output.accept(MEOItems.JUNGLE_BARK);
                output.accept(MEOItems.ACACIA_BARK);
                output.accept(MEOItems.DARK_OAK_BARK);
                output.accept(MEOItems.MANGROVE_BARK);
                output.accept(MEOItems.CHERRY_BARK);
                output.accept(MEOItems.PALE_OAK_BARK);
                output.accept(MEOItems.CRIMSON_BARK);
                output.accept(MEOItems.WARPED_BARK);

                output.accept(MEOBlocks.OAK_ROOF_FRAME);
                output.accept(MEOBlocks.SPRUCE_ROOF_FRAME);
                output.accept(MEOBlocks.BIRCH_ROOF_FRAME);
                output.accept(MEOBlocks.JUNGLE_ROOF_FRAME);
                output.accept(MEOBlocks.ACACIA_ROOF_FRAME);
                output.accept(MEOBlocks.DARK_OAK_ROOF_FRAME);
                output.accept(MEOBlocks.MANGROVE_ROOF_FRAME);
                output.accept(MEOBlocks.CHERRY_ROOF_FRAME);
                output.accept(MEOBlocks.PALE_OAK_ROOF_FRAME);
                output.accept(MEOBlocks.CRIMSON_ROOF_FRAME);
                output.accept(MEOBlocks.WARPED_ROOF_FRAME);

                output.accept(MEOBlocks.OAK_WALL_FRAME);
                output.accept(MEOBlocks.SPRUCE_WALL_FRAME);
                output.accept(MEOBlocks.BIRCH_WALL_FRAME);
                output.accept(MEOBlocks.JUNGLE_WALL_FRAME);
                output.accept(MEOBlocks.ACACIA_WALL_FRAME);
                output.accept(MEOBlocks.DARK_OAK_WALL_FRAME);
                output.accept(MEOBlocks.MANGROVE_WALL_FRAME);
                output.accept(MEOBlocks.CHERRY_WALL_FRAME);
                output.accept(MEOBlocks.PALE_OAK_WALL_FRAME);
                output.accept(MEOBlocks.CRIMSON_WALL_FRAME);
                output.accept(MEOBlocks.WARPED_WALL_FRAME);

                output.accept(MEOItems.GRANITE_CHUNK);
                output.accept(MEOItems.ANDESITE_CHUNK);
                output.accept(MEOItems.DIORITE_CHUNK);
                output.accept(MEOItems.DRIPSTONE_CHUNK);
                output.accept(MEOItems.SULFUR_CHUNK);
                output.accept(MEOItems.CINNABAR_CHUNK);
                output.accept(MEOItems.OBSIDIAN_SHARD);
                output.accept(MEOItems.TUFF_CHUNK);
                output.accept(MEOItems.CALCITE_CHUNK);
                output.accept(MEOItems.SANDSTONE_CHUNK);
                output.accept(MEOItems.RED_SANDSTONE_CHUNK);
                output.accept(MEOItems.NETHERRACK_CHUNK);
                output.accept(MEOItems.BLACKSTONE_CHUNK);
                output.accept(MEOItems.BASALT_CHUNK);
                output.accept(MEOItems.END_STONE_CHUNK);

                output.accept(MEOItems.FLINT_HATCHET_HEAD);
                output.accept(MEOItems.FLINT_PICK_HEAD);
                output.accept(MEOItems.FLINT_SPADE_HEAD);
                output.accept(MEOItems.FLINT_HOE_HEAD);
                output.accept(MEOItems.FLINT_KNIFE_HEAD);
                output.accept(MEOItems.FLINT_SPEAR_HEAD);
                output.accept(MEOItems.FLINT_ARROWHEAD);

                output.accept(MEOItems.FLINT_HATCHET);
                output.accept(MEOItems.FLINT_PICK);
                output.accept(MEOItems.FLINT_SPADE);
                output.accept(MEOItems.FLINT_HOE);
                output.accept(MEOItems.FLINT_KNIFE);
                output.accept(MEOItems.FLINT_SPEAR);

                output.accept(MEOItems.FLINT_SCRAPER);
                output.accept(MEOItems.FLINT_FLAKE);

                output.accept(MEOItems.TINDER_BUNDLE);

                output.accept(MEOBlocks.DRYING_TRAY);
                output.accept(MEOItems.WOODEN_STAKE);

                output.accept(MEOBlocks.BREAKING_STONE);
                output.accept(MEOBlocks.BREAKING_DEEPSLATE);

                output.accept(MEOBlocks.OAK_STUMP);
                output.accept(MEOBlocks.SPRUCE_STUMP);
                output.accept(MEOBlocks.BIRCH_STUMP);
                output.accept(MEOBlocks.JUNGLE_STUMP);
                output.accept(MEOBlocks.ACACIA_STUMP);
                output.accept(MEOBlocks.DARK_OAK_STUMP);
                output.accept(MEOBlocks.MANGROVE_STUMP);
                output.accept(MEOBlocks.CHERRY_STUMP);
                output.accept(MEOBlocks.PALE_OAK_STUMP);
                output.accept(MEOBlocks.WARPED_STUMP);
                output.accept(MEOBlocks.CRIMSON_STUMP);

                output.accept(MEOBlocks.BREAKING_OAK_STUMP);
                output.accept(MEOBlocks.BREAKING_SPRUCE_STUMP);
                output.accept(MEOBlocks.BREAKING_BIRCH_STUMP);
                output.accept(MEOBlocks.BREAKING_JUNGLE_STUMP);
                output.accept(MEOBlocks.BREAKING_ACACIA_STUMP);
                output.accept(MEOBlocks.BREAKING_DARK_OAK_STUMP);
                output.accept(MEOBlocks.BREAKING_MANGROVE_STUMP);
                output.accept(MEOBlocks.BREAKING_CHERRY_STUMP);
                output.accept(MEOBlocks.BREAKING_PALE_OAK_STUMP);
                output.accept(MEOBlocks.BREAKING_WARPED_STUMP);
                output.accept(MEOBlocks.BREAKING_CRIMSON_STUMP);

                output.accept(MEOBlocks.BREAKING_OAK_LOG);
                output.accept(MEOBlocks.BREAKING_SPRUCE_LOG);
                output.accept(MEOBlocks.BREAKING_BIRCH_LOG);
                output.accept(MEOBlocks.BREAKING_JUNGLE_LOG);
                output.accept(MEOBlocks.BREAKING_ACACIA_LOG);
                output.accept(MEOBlocks.BREAKING_DARK_OAK_LOG);
                output.accept(MEOBlocks.BREAKING_MANGROVE_LOG);
                output.accept(MEOBlocks.BREAKING_CHERRY_LOG);
                output.accept(MEOBlocks.BREAKING_PALE_OAK_LOG);
                output.accept(MEOBlocks.BREAKING_WARPED_STEM);
                output.accept(MEOBlocks.BREAKING_CRIMSON_STEM);

                output.accept(MEOItems.STEEL_INGOT);

                output.accept(MEOItems.STEEL_SWORD);
                output.accept(MEOItems.STEEL_PICKAXE);
                output.accept(MEOItems.STEEL_AXE);
                output.accept(MEOItems.STEEL_SPEAR);
                output.accept(MEOItems.STEEL_HOE);
                output.accept(MEOItems.STEEL_SHOVEL);

                output.accept(MEOItems.STEEL_HELMET);
                output.accept(MEOItems.STEEL_CHESTPLATE);
                output.accept(MEOItems.STEEL_LEGGINGS);
                output.accept(MEOItems.STEEL_BOOTS);
            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, MEO_CREATIVE_TAB_KEY, MEO_CREATIVE_TAB);
    }
}

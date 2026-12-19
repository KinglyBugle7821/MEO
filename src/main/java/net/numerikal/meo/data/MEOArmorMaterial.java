package net.numerikal.meo.data;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.*;
import net.numerikal.meo.MEO;

import java.util.Map;

public class MEOArmorMaterial {
    public static final int STEEL_BASE_DURABILITY = 30;
    public static final int FUR_BASE_DURABILITY = 6;

    public static final ResourceKey<EquipmentAsset> STEEL_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, MEO.id("steel"));
    public static final ResourceKey<EquipmentAsset> FUR_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, MEO.id("fur"));

    public static final ArmorMaterial STEEL = new ArmorMaterial(
            STEEL_BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 6,
                    ArmorType.LEGGINGS, 8,
                    ArmorType.BOOTS, 3
            ),
            10,
            SoundEvents.ARMOR_EQUIP_IRON,
            2.0F,
            0.0F,
            MEOTags.Items.STEEL_MATERIAL,
            STEEL_ARMOR_MATERIAL_KEY
    );
    public static final ArmorMaterial FUR = new ArmorMaterial(
            FUR_BASE_DURABILITY,
            ArmorMaterials.makeDefense(1, 2, 4, 1, 4),
            15, SoundEvents.ARMOR_EQUIP_LEATHER,
            0.0f,
            0.0f,
            ItemTags.REPAIRS_LEATHER_ARMOR,
            FUR_ARMOR_MATERIAL_KEY);
}

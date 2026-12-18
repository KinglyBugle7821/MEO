package net.numerikal.meo.data;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;

public class MEOToolMaterials {
    public static final ToolMaterial FLINT_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            10,
            1.0F,
            0.0F,
            15,
            MEOTags.Items.REPAIRS_FLINT_TOOL
    );
    public static final ToolMaterial REINFORCED_FLINT_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            48,
            2.0F,
            0.0F,
            15,
            MEOTags.Items.REPAIRS_FLINT_TOOL
    );

    public static final ToolMaterial STEEL_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1250,
            7.0F,
            3.0F,
            10,
            MEOTags.Items.STEEL_MATERIAL
    );
}

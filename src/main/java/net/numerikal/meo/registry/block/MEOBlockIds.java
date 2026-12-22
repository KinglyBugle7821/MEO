package net.numerikal.meo.registry.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.numerikal.meo.MEO;

public class MEOBlockIds {
    public static ResourceKey<Block> CLAY_TABLE = create("clay_table");
    public static ResourceKey<Block> CAMPFIRE = create("campfire");
    public static ResourceKey<Block> CARPENTER_BENCH = create("carpenter_bench");
    public static ResourceKey<Block> CHARCOAL_PILE = create("charcoal_pile");
    public static ResourceKey<Block> CHARCOAL_PILE_BASE = create("charcoal_pile_base");

    private static ResourceKey<Block> create(String name) {
        Identifier id = MEO.id(name);
        return ResourceKey.create(Registries.BLOCK, id);
    }
}

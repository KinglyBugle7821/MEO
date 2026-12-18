package net.numerikal.meo.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricEntityLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.concurrent.CompletableFuture;

public class MEOEntityLootTableProvider extends FabricEntityLootSubProvider {
    protected MEOEntityLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate() {
        add(EntityTypes.GOAT,
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(UniformGenerator.between(0, 1))
                                        .add(
                                                LootItem.lootTableItem(MEOItems.TALLOW)
                                                        .setWeight(1)
                                        )
                        )
        );
    }
}

package net.numerikal.meo.event;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.numerikal.meo.registry.items.MEOItems;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class MEOEntityDropEvent {

    private static final Set<ResourceKey<LootTable>> LOCATIONS = new HashSet<>();
    private static final Set<ResourceKey<LootTable>> IMMUTABLE_LOCATIONS = Collections.unmodifiableSet(LOCATIONS);

    public static final Object[] MAMMALS = {
            BuiltInLootTables.SHEEP,
            register("entities/cow"),
            register("entities/pig"),
            register("entities/mooshroom"),
            register("entities/horse"),
            register("entities/donkey"),
            register("entities/mule"),
            register("entities/llama"),
            register("entities/camel"),
            register("entities/rabbit"),
            register("entities/polar_bear")
    };
    private MEOEntityDropEvent() {}

    private static void registerLootTableModification() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            for (Object mammal : MAMMALS) {
                if (key.equals(mammal)) {
                    tableBuilder.withPool(
                            LootPool.lootPool()
                                    .setRolls(UniformGenerator.between(1, 3))
                                    .add(LootItem.lootTableItem(MEOItems.TALLOW))
                    );
                }
            }
        });
    }
    private static ResourceKey<LootTable> register(String location) {
        return register(ResourceKey.create(Registries.LOOT_TABLE, Identifier.withDefaultNamespace(location)));
    }
    private static ResourceKey<LootTable> register(ResourceKey<LootTable> location) {
        if (LOCATIONS.add(location)) {
            return location;
        }
        throw new IllegalArgumentException(String.valueOf(location.identifier()) + " is already a registered built-in loot table");
    }
    public static Set<ResourceKey<LootTable>> all() {
        return IMMUTABLE_LOCATIONS;
    }
    public static void initialize() {
        registerLootTableModification();
    }
}

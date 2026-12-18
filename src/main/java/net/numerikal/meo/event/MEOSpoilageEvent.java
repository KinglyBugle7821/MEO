package net.numerikal.meo.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.numerikal.meo.data.MEOTags;
import net.numerikal.meo.registry.items.MEOItems;
import net.numerikal.meo.registry.misc.MEOComponents;

import java.util.HashSet;
import java.util.Set;

public class MEOSpoilageEvent {
    private static final Set<LevelChunk> LOADED_CHUNKS = new HashSet<>();

    public static void initialize() {
        ServerChunkEvents.CHUNK_LOAD.register((world, chunk, generated) -> {
            LOADED_CHUNKS.add(chunk);
        });

        ServerChunkEvents.CHUNK_UNLOAD.register((world, chunk) -> {
            LOADED_CHUNKS.remove(chunk);
        });

        ServerLifecycleEvents.SERVER_STOPPED.register(server -> LOADED_CHUNKS.clear());
    }
    public static void tickContainer(Container container, Level level) {
        boolean modified = false;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stack = container.getItem(i);

            if (stack.is(MEOTags.Items.FOODS_THAT_SPOIL)) {
                if (initializeSpoilTime(stack)) {
                    modified = true;
                }

                if (stack.isEmpty()) continue;

                if (level.getGameTime() % (20 * 60) == 0) {
                    if (reduceSpoilTime(stack, true)) {
                        modified = true;
                    }
                }
            }
        }
        if (modified) {
            container.setChanged();
        }
    }

    public static void tickLevel(ServerLevel level) {
        for (LevelChunk chunk : new HashSet<>(LOADED_CHUNKS)) {

            if (chunk.getLevel() != level) continue;

            for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
                if (blockEntity instanceof Container container) {
                    tickContainer(container, level);
                }
            }
        }
    }
    public static void serverTick(Player player){
        boolean modified = false;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);

            if (stack.is(MEOTags.Items.FOODS_THAT_SPOIL)){
                if (initializeSpoilTime(stack)) {
                    modified = true;
                }

                if (player.level().getGameTime() % (20 * 60) == 0){
                    if (reduceSpoilTime(stack, false)) {
                        modified = true;
                    }
                }
            }
        }
        if (modified) {
            player.getInventory().setChanged();
        }
    }
    private static boolean initializeSpoilTime(ItemStack stack) {
        boolean modified = false;

        modified |= setSpoilTime(Items.TROPICAL_FISH, 1 * 20f, 2 * 20f, stack);
        modified |= setSpoilTime(Items.PUFFERFISH, 1 * 20f, 2 * 20f, stack);
        modified |= setSpoilTime(Items.APPLE, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(Items.CARROT, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(Items.BEETROOT, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(Items.POTATO, 14 * 20f, 20 * 20f, stack);
        modified |= setSpoilTime(Items.MELON_SLICE, 4 * 20f, 5 * 20f, stack);
        modified |= setSpoilTime(Items.GLOW_BERRIES, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.SWEET_BERRIES, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.CHORUS_FRUIT, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(Items.BAKED_POTATO, 4 * 20f, 6 * 20f, stack);
        modified |= setSpoilTime(Items.BREAD, 7 * 20f, 10 * 20f, stack);
        modified |= setSpoilTime(Items.PUMPKIN_PIE, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.CAKE, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.RABBIT_STEW, 1 * 20f, 2 * 20f, stack);
        modified |= setSpoilTime(Items.MUSHROOM_STEW, 1 * 20f, 2 * 20f, stack);
        modified |= setSpoilTime(Items.BEETROOT_SOUP, 1 * 20f, 2 * 20f, stack);
        modified |= setSpoilTime(Items.SUSPICIOUS_STEW, 1 * 20f, 2 * 20f, stack);
        modified |= setSpoilTime(Items.COOKIE, 14 * 20f, 20 * 20f, stack);
        modified |= setSpoilTime(Items.DRIED_KELP, 30 * 20f, 45 * 20f, stack);

        modified |= setSpoilTime(Items.BEEF, 3 * 20f, 4 * 20f, stack);
        modified |= setSpoilTime(Items.PORKCHOP, 3 * 20f, 4 * 20f, stack);
        modified |= setSpoilTime(Items.RABBIT, 2 * 20f, 3 * 20f, stack);
        modified |= setSpoilTime(Items.CHICKEN, 2 * 20f, 3 * 20f, stack);
        modified |= setSpoilTime(Items.MUTTON, 3 * 20f, 4 * 20f, stack);
        modified |= setSpoilTime(Items.COD, 2 * 20f, 3 * 20f, stack);
        modified |= setSpoilTime(Items.SALMON, 2 * 20f, 3 * 20f, stack);

        modified |= setSpoilTime(Items.COOKED_BEEF, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.COOKED_PORKCHOP, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.COOKED_RABBIT, 4 * 20f, 6 * 20f, stack);
        modified |= setSpoilTime(Items.COOKED_CHICKEN, 4 * 20f, 6 * 20f, stack);
        modified |= setSpoilTime(Items.COOKED_MUTTON, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(Items.COOKED_COD, 4 * 20f, 6 * 20f, stack);
        modified |= setSpoilTime(Items.COOKED_SALMON, 4 * 20f, 6 * 20f, stack);

        modified |= setSpoilTime(MEOItems.DRIED_BEEF, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(MEOItems.DRIED_PORKCHOP, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(MEOItems.DRIED_RABBIT, 8 * 20f, 12 * 20f, stack);
        modified |= setSpoilTime(MEOItems.DRIED_CHICKEN, 8 * 20f, 12 * 20f, stack);
        modified |= setSpoilTime(MEOItems.DRIED_MUTTON, 10 * 20f, 14 * 20f, stack);
        modified |= setSpoilTime(MEOItems.DRIED_COD, 8 * 20f, 12 * 20f, stack);
        modified |= setSpoilTime(MEOItems.DRIED_SALMON, 8 * 20f, 12 * 20f, stack);

        modified |= setSpoilTime(MEOItems.SMOKED_BEEF, 6 * 20f, 8 * 20f, stack);
        modified |= setSpoilTime(MEOItems.SMOKED_PORKCHOP, 6 * 20f, 8 * 20f, stack);
        modified |= setSpoilTime(MEOItems.SMOKED_RABBIT, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(MEOItems.SMOKED_CHICKEN, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(MEOItems.SMOKED_MUTTON, 6f * 20f, 8 * 20f, stack);
        modified |= setSpoilTime(MEOItems.SMOKED_COD, 5 * 20f, 7 * 20f, stack);
        modified |= setSpoilTime(MEOItems.SMOKED_SALMON, 5 * 20f, 7 * 20f, stack);

        return modified;
    }

    private static boolean reduceSpoilTime(ItemStack stack, boolean container) {
        var component = container ? MEOComponents.CONTAINER_SPOIL_TIME : MEOComponents.SPOIL_TIME;
        float prevSpoilTime = stack.getOrDefault(component, 1f);
        boolean prevSpoiled = stack.getOrDefault(MEOComponents.IS_SPOILED, false);
        float spoilTime = Math.max(0, prevSpoilTime - 1);
        boolean changed = false;
        if (Float.compare(spoilTime, prevSpoilTime) != 0) {
            stack.set(component, spoilTime);
            changed = true;
        }
        if (spoilTime <= 0 && !prevSpoiled) {
            stack.set(MEOComponents.IS_SPOILED, true);
            changed = true;
        }
        return changed;
    }

    public static boolean setSpoilTime(Item food, float inventorySpoilTime, float containerSpoilTime, ItemStack stack){
        if (!stack.is(food)) return false;
        boolean modified = false;
        if (!stack.has(MEOComponents.SPOIL_TIME)) {
            stack.set(MEOComponents.SPOIL_TIME, inventorySpoilTime);
            modified = true;
        }
        if (!stack.has(MEOComponents.CONTAINER_SPOIL_TIME)) {
            stack.set(MEOComponents.CONTAINER_SPOIL_TIME, containerSpoilTime);
            modified = true;
        }
        if (!stack.has(MEOComponents.IS_SPOILED)) {
            stack.set(MEOComponents.IS_SPOILED, false);
            modified = true;
        }
        return modified;
    }
}


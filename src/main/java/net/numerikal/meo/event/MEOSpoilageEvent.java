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

            if (stack.is(MEOTags.FOODS_THAT_SPOIL)) {
                if (initializeSpoilTime(stack)) {
                    modified = true;
                }

                if (stack.isEmpty()) continue;

                if (level.getGameTime() % (20 * 60 * 10) == 0) {
                    if (reduceSpoilTime(stack)) {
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

            if (stack.is(MEOTags.FOODS_THAT_SPOIL)){
                if (initializeSpoilTime(stack)) {
                    modified = true;
                }

                if (player.level().getGameTime() % (20 * 60 * 5) == 0){
                    if (reduceSpoilTime(stack)) {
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
        modified |= setSpoilTime(Items.RABBIT_STEW, 1 * 4f, stack);

        modified |= setSpoilTime(Items.SUSPICIOUS_STEW, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_PORKCHOP, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_BEEF, 1 * 4f, stack);
        modified |= setSpoilTime(Items.BEETROOT_SOUP, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_CHICKEN, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_MUTTON, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_SALMON, 1 * 4f, stack);
        modified |= setSpoilTime(Items.MUSHROOM_STEW, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_COD, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COOKED_RABBIT, 1 * 4f, stack);

        modified |= setSpoilTime(Items.BEEF, 1 * 4f, stack);
        modified |= setSpoilTime(Items.PORKCHOP, 1 * 4f, stack);
        modified |= setSpoilTime(Items.RABBIT, 1 * 4f, stack);
        modified |= setSpoilTime(Items.CHICKEN, 1 * 4f, stack);
        modified |= setSpoilTime(Items.COD, 1 * 4f, stack);
        modified |= setSpoilTime(Items.MUTTON, 1 * 4f, stack);
        modified |= setSpoilTime(Items.SALMON, 1 * 4f, stack);
        modified |= setSpoilTime(Items.PUFFERFISH, 1 * 4f, stack);
        modified |= setSpoilTime(Items.TROPICAL_FISH, 1 * 4f, stack);

        modified |= setSpoilTime(Items.APPLE, 2 * 4f, stack);
        modified |= setSpoilTime(Items.CHORUS_FRUIT, 2 * 4f, stack);
        modified |= setSpoilTime(Items.CARROT, 2 * 4f, stack);
        modified |= setSpoilTime(Items.GLOW_BERRIES, 2 * 4f, stack);
        modified |= setSpoilTime(Items.MELON_SLICE, 2 * 4f, stack);
        modified |= setSpoilTime(Items.SWEET_BERRIES, 2 * 4f, stack);
        modified |= setSpoilTime(Items.BEETROOT, 2 * 4f, stack);
        modified |= setSpoilTime(Items.POTATO, 2 * 4f, stack);

        modified |= setSpoilTime(Items.PUMPKIN_PIE, 4 * 4f, stack);
        modified |= setSpoilTime(Items.COOKIE, 4 * 4f, stack);
        modified |= setSpoilTime(Items.DRIED_KELP, 4 * 4f, stack);
        modified |= setSpoilTime(Items.BAKED_POTATO, 4 * 4f, stack);
        modified |= setSpoilTime(Items.BREAD, 4 * 4f, stack);
        modified |= setSpoilTime(Items.CAKE, 4 * 4f, stack);
        return modified;
    }

    private static boolean reduceSpoilTime(ItemStack stack) {
        float prevSpoilTime = stack.getOrDefault(MEOComponents.SPOIL_TIME, 1f);
        boolean prevSpoiled = stack.getOrDefault(MEOComponents.IS_SPOILED, false);
        float spoilTime = Math.max(0, prevSpoilTime - 1);
        boolean changed = false;
        if (Float.compare(spoilTime, prevSpoilTime) != 0) {
            stack.set(MEOComponents.SPOIL_TIME, spoilTime);
            changed = true;
        }
        if (spoilTime <= 0 && !prevSpoiled) {
            stack.set(MEOComponents.IS_SPOILED, true);
            changed = true;
        }
        return changed;
    }

    public static boolean setSpoilTime(Item food, float spoilTime, ItemStack stack){
        if ((!stack.has(MEOComponents.SPOIL_TIME) && !stack.has(MEOComponents.IS_SPOILED)) && stack.is(food)){
            stack.set(MEOComponents.SPOIL_TIME, spoilTime);
            stack.set(MEOComponents.IS_SPOILED, false);
            return true;
        }
        return false;
    }
}
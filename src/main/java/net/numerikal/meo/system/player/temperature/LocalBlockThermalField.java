package net.numerikal.meo.system.player.temperature;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.numerikal.meo.block.CampfireBlock;
import net.numerikal.meo.block.property.FireSize;
import net.numerikal.meo.registry.block.MEOBlocks;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/** Samples nearby heat and cold sources as an ambient temperature modifier. */
public final class LocalBlockThermalField {
    private static final int MAX_SCAN_RADIUS = 7;
    private static final double MIN_ADJUSTMENT = -15.0;
    private static final double MAX_ADJUSTMENT = 20.0;
    private static final int[][] SCAN_OFFSETS = createScanOffsets();

    private record ThermalSource(double strength, int radius, Predicate<BlockState> activeWhen) {}

    private static final Map<Block, ThermalSource> SOURCES = createSources();

    private LocalBlockThermalField() {}

    private static int[][] createScanOffsets() {
        int[][] offsets = new int[(2 * MAX_SCAN_RADIUS + 1) * (2 * MAX_SCAN_RADIUS + 1)
                * (2 * MAX_SCAN_RADIUS + 1)][3];
        int index = 0;
        int radiusSquared = MAX_SCAN_RADIUS * MAX_SCAN_RADIUS;
        for (int x = -MAX_SCAN_RADIUS; x <= MAX_SCAN_RADIUS; x++) {
            for (int y = -MAX_SCAN_RADIUS; y <= MAX_SCAN_RADIUS; y++) {
                for (int z = -MAX_SCAN_RADIUS; z <= MAX_SCAN_RADIUS; z++) {
                    if (x * x + y * y + z * z <= radiusSquared) {
                        offsets[index++] = new int[]{x, y, z};
                    }
                }
            }
        }
        int[][] sphere = new int[index][3];
        System.arraycopy(offsets, 0, sphere, 0, index);
        return sphere;
    }

    private static Map<Block, ThermalSource> createSources() {
        Map<Block, ThermalSource> sources = new HashMap<>();
        register(sources, Blocks.TORCH, 4.0, 6);
        register(sources, Blocks.WALL_TORCH, 4.0, 6);
        register(sources, Blocks.SOUL_TORCH, 3.0, 5);
        register(sources, Blocks.SOUL_WALL_TORCH, 3.0, 5);
        register(sources, Blocks.LANTERN, 4.0, 4);
        register(sources, Blocks.SOUL_LANTERN, 3.0, 4);
        register(sources, Blocks.FIRE, 7.0, 4);
        register(sources, Blocks.SOUL_FIRE, 6.0, 4);
        registerLit(sources, Blocks.CAMPFIRE, 12.0, 7);
        registerSpecialLit(sources, MEOBlocks.CAMPFIRE, 12.0, 7);
        registerLit(sources, Blocks.SOUL_CAMPFIRE, 11.0, 7);
        registerLit(sources, Blocks.FURNACE, 5.0, 4);
        registerLit(sources, Blocks.BLAST_FURNACE, 5.0, 4);
        registerLit(sources, Blocks.SMOKER, 5.0, 4);
        register(sources, Blocks.LAVA, 14.0, 7);
        register(sources, Blocks.MAGMA_BLOCK, 3.0, 3);
        register(sources, Blocks.SNOW_BLOCK, -2.0, 2);
        register(sources, Blocks.SNOW, -2.0, 2);
        register(sources, Blocks.ICE, -2.0, 3);
        register(sources, Blocks.PACKED_ICE, -3.0, 4);
        register(sources, Blocks.BLUE_ICE, -4.0, 5);
        register(sources, Blocks.POWDER_SNOW, -5.0, 3);
        return Map.copyOf(sources);
    }

    private static void registerSpecialLit(Map<Block, ThermalSource> sources, Block block, double strength, int radius) {
        sources.put(block, new ThermalSource(
                strength, radius,
                state -> state.hasProperty(CampfireBlock.FIRE_SIZE)
                        && state.getValue(CampfireBlock.FIRE_SIZE) != FireSize.NONE
        ));
    }

    private static void register(Map<Block, ThermalSource> sources, Block block, double strength, int radius) {
        sources.put(block, new ThermalSource(strength, radius, state -> true));
    }

    private static void registerLit(Map<Block, ThermalSource> sources, Block block, double strength, int radius) {
        sources.put(block, new ThermalSource(
                strength,
                radius,
                state -> state.hasProperty(BlockStateProperties.LIT)
                        && state.getValue(BlockStateProperties.LIT)
        ));
    }

    public static double getTemperatureOffset(Level level, Player player) {
        double playerX = player.getX();
        double playerY = player.getY() + player.getBbHeight() * 0.5;
        double playerZ = player.getZ();
        int centerX = BlockPos.containing(playerX, playerY, playerZ).getX();
        int centerY = BlockPos.containing(playerX, playerY, playerZ).getY();
        int centerZ = BlockPos.containing(playerX, playerY, playerZ).getZ();
        BlockPos.MutableBlockPos position = new BlockPos.MutableBlockPos();
        double total = 0.0;

        for (int[] offset : SCAN_OFFSETS) {
            int x = centerX + offset[0];
            int y = centerY + offset[1];
            int z = centerZ + offset[2];
            if (!level.hasChunk(x >> 4, z >> 4)) continue;

            double dx = x + 0.5 - playerX;
            double dy = y + 0.5 - playerY;
            double dz = z + 0.5 - playerZ;
            position.set(x, y, z);
            BlockState state = level.getBlockState(position);
            ThermalSource source = SOURCES.get(state.getBlock());
            if (source == null || !source.activeWhen().test(state)) continue;

            double distanceSquared = dx * dx + dy * dy + dz * dz;
            double radiusSquared = source.radius() * source.radius();
            if (distanceSquared >= radiusSquared) continue;

            double proximity = 1.0 - Math.sqrt(distanceSquared / radiusSquared);
            total += source.strength() * proximity * proximity;
        }

        return Math.clamp(total, MIN_ADJUSTMENT, MAX_ADJUSTMENT);
    }
}

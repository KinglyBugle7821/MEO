package net.numerikal.meo.util;

import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;
import java.util.OptionalInt;

public interface UpSelectableSlotContainer {
    int getRows();

    int getColumns();


    default OptionalInt getHitSlot(
            final BlockHitResult hitResult,
            final Direction facing
    ) {
        return getRelativeHitCoordinatesForTopFace(hitResult)
                .map(hitCoords -> {
                    float x = hitCoords.x;
                    float z = hitCoords.y;

                    int row;
                    int column;

                    switch (facing) {
                        case NORTH -> {
                            row = getSection(1.0F - z, getRows());
                            column = getSection(x, getColumns());
                        }
                        case EAST -> {
                            row = getSection(x, getRows());
                            column = getSection(z, getColumns());
                        }
                        case SOUTH -> {
                            row = getSection(z, getRows());
                            column = getSection(1.0F - x, getColumns());
                        }
                        case WEST -> {
                            row = getSection(1.0F - x, getRows());
                            column = getSection(1.0F - z, getColumns());
                        }
                        default -> throw new IllegalArgumentException(
                                "Unsupported facing: " + facing
                        );
                    }

                    return OptionalInt.of(
                            column + row * getColumns()
                    );
                })
                .orElseGet(OptionalInt::empty);
    }


    private static Optional<Vec2> getRelativeHitCoordinatesForTopFace(final BlockHitResult hitResult) {
        if (hitResult.getDirection() != Direction.UP) return Optional.empty();

        Vec3 hitLocation = hitResult.getLocation();

        double relativeX = hitLocation.x() - hitResult.getBlockPos().getX();
        double relativeZ = hitLocation.z() - hitResult.getBlockPos().getZ();

        return Optional.of(new Vec2((float) relativeX, (float) relativeZ));
    }

    private static int getSection(final float relativeCoordinate, final int maxSections) {
        float targetedPixel = relativeCoordinate * 16.0F;
        float sectionSize = 16.0F / maxSections;

        return Mth.clamp(Mth.floor(targetedPixel / sectionSize), 0, maxSections - 1);
    }
}

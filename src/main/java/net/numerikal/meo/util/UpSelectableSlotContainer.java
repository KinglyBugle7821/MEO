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

    default OptionalInt getHitSlot(final BlockHitResult hitResult) {
        return getRelativeHitCoordinatesForTopFace(hitResult).map(hitCoords -> {
            int row = getSection(1.0F - hitCoords.y, this.getRows());
            int column = getSection(hitCoords.x, this.getColumns());
            return OptionalInt.of(column + row * this.getColumns());
        }).orElseGet(OptionalInt::empty);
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

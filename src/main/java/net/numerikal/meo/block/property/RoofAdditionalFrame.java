package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum RoofAdditionalFrame implements StringRepresentable {
    NONE("none"),
    RIGHT("right"),
    LEFT("left"),
    RIGHT_LEFT("right_left");

    private final String name;

    RoofAdditionalFrame(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

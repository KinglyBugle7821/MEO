package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum WallFilling implements StringRepresentable {
    NONE("none"),
    THATCH("thatch");

    private final String name;

    WallFilling(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

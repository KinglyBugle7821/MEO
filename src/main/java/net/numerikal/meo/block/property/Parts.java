package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum Parts implements StringRepresentable {
    LEFT("left"),
    RIGHT("right");

    private final String name;

    Parts(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

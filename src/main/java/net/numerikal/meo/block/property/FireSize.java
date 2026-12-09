package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum FireSize implements StringRepresentable {
    NONE("none"),
    SMALL("small"),
    MEDIUM("medium"),
    BIG("big");

    private final String name;

    FireSize(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

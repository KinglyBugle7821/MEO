package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum RoofFilling implements StringRepresentable {
    NONE("none"),
    THATCH("thatch"),
    DAUB("daub");

    private final String name;

    RoofFilling(String name){
        this.name = name;
    }
    @Override
    public String getSerializedName() {
        return name;
    }
}

package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum PotteryTypes implements StringRepresentable {
    BLANK("blank"),
    CLUMP("clump");

    private final String name;

    PotteryTypes(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

package net.numerikal.meo.block.property;

import net.minecraft.util.StringRepresentable;

public enum LogTypes implements StringRepresentable {
    OAK("oak"),
    SPRUCE("spruce"),
    BIRCH("birch"),
    JUNGLE("jungle"),
    ACACIA("acacia"),
    DARK_OAK("dark_oak"),
    MANGROVE("mangrove"),
    CHERRY("cherry"),
    PALE_OAK("pale_oak"),
    CRIMSON("crimson"),
    WARPED("warped");

    private final String name;

    LogTypes(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

package net.numerikal.meo.block.property;

import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class MEOBlockStateProperties {
    public static final BooleanProperty LID = BooleanProperty.create("lid");
    public static final EnumProperty<Parts> PARTS = EnumProperty.create("parts", Parts.class);
}

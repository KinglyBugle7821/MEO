package net.numerikal.meo.block.property;

import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class MEOBlockStateProperties {
    public static final BooleanProperty LID = BooleanProperty.create("lid");
    public static final EnumProperty<Parts> PARTS = EnumProperty.create("parts", Parts.class);
    public static final IntegerProperty COMPOST_BIN_LEVEL = IntegerProperty.create("level", 0, 15);
    public static final BooleanProperty COMPOST_BIN_READY = BooleanProperty.create("ready");
}

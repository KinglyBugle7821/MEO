package net.numerikal.meo.data;

import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.numerikal.meo.block.property.Parts;

public class MEOBlockStateProperties {
    public static final BooleanProperty LID = BooleanProperty.create("lid");
    public static final EnumProperty<Parts> PARTS = EnumProperty.create("parts", Parts.class);
    public static final IntegerProperty COMPOST_BIN_LEVEL = IntegerProperty.create("level", 0, 15);
    public static final BooleanProperty READY = BooleanProperty.create("ready");
    public static final BooleanProperty LOG_TREE = BooleanProperty.create("log_tree");

    public static final IntegerProperty CHARCOAL_PILE_BASE_STAGE = IntegerProperty.create("stage", 0, 4);
}

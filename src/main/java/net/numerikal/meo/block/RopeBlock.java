package net.numerikal.meo.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RopeBlock extends BranchingBlock {
    private static final VoxelShape CENTER = Shapes.box(
            6 / 16.0, 6 / 16.0, 6 / 16.0,
            10 / 16.0, 10 / 16.0, 10 / 16.0
    );

    private static final VoxelShape DOWN_SHAPE = Shapes.box(
            6 / 16.0, 0, 6 / 16.0,
            10 / 16.0, 6 / 16.0, 10 / 16.0
    );

    private static final VoxelShape UP_SHAPE = Shapes.box(
            6 / 16.0, 10 / 16.0, 6 / 16.0,
            10 / 16.0, 1, 10 / 16.0
    );

    private static final VoxelShape NORTH_SHAPE = Shapes.box(
            6 / 16.0, 6 / 16.0, 0,
            10 / 16.0, 10 / 16.0, 6 / 16.0
    );

    private static final VoxelShape SOUTH_SHAPE = Shapes.box(
            6 / 16.0, 6 / 16.0, 10 / 16.0,
            10 / 16.0, 10 / 16.0, 1
    );

    private static final VoxelShape EAST_SHAPE = Shapes.box(
            10 / 16.0, 6 / 16.0, 6 / 16.0,
            1, 10 / 16.0, 10 / 16.0
    );

    private static final VoxelShape WEST_SHAPE = Shapes.box(
            0, 6 / 16.0, 6 / 16.0,
            6 / 16.0, 10 / 16.0, 10 / 16.0
    );

    private static final VoxelShape[] SHAPES = createShapes();

    private static VoxelShape[] createShapes() {
        VoxelShape[] shapes = new VoxelShape[64];

        for (int i = 0; i < 64; i++) {
            VoxelShape shape = CENTER;

            if ((i & 1) != 0)
                shape = Shapes.or(shape, DOWN_SHAPE);

            if ((i & 2) != 0)
                shape = Shapes.or(shape, UP_SHAPE);

            if ((i & 4) != 0)
                shape = Shapes.or(shape, NORTH_SHAPE);

            if ((i & 8) != 0)
                shape = Shapes.or(shape, SOUTH_SHAPE);

            if ((i & 16) != 0)
                shape = Shapes.or(shape, EAST_SHAPE);

            if ((i & 32) != 0)
                shape = Shapes.or(shape, WEST_SHAPE);

            shapes[i] = shape;
        }

        return shapes;
    }
    private int getShapeIndex(BlockState state) {
        int index = 0;

        if (state.getValue(DOWN))  index |= 1;
        if (state.getValue(UP))    index |= 2;
        if (state.getValue(NORTH)) index |= 4;
        if (state.getValue(SOUTH)) index |= 8;
        if (state.getValue(EAST))  index |= 16;
        if (state.getValue(WEST))  index |= 32;

        return index;
    }

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        return SHAPES[getShapeIndex(state)];
    }
    public RopeBlock(Properties properties) {
        super(properties);

        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(NORTH, false)
                        .setValue(EAST, false)
                        .setValue(SOUTH, false)
                        .setValue(WEST, false)
                        .setValue(UP, false)
                        .setValue(DOWN, false)
        );
    }


    @Override
    protected MapCodec<? extends BranchingBlock> codec() {
        return simpleCodec(RopeBlock::new);
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NORTH, EAST, SOUTH, WEST, UP, DOWN);
    }
}

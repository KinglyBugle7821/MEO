package net.numerikal.meo.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.block.entity.CarpenterBenchBlockEntity;
import net.numerikal.meo.client.renderer.renderstates.CarpenterBenchBlockEntityRenderState;
import org.jspecify.annotations.Nullable;

public class CarpenterBenchBlockEntityRenderer implements BlockEntityRenderer<CarpenterBenchBlockEntity, CarpenterBenchBlockEntityRenderState> {

    public static final Vec3[] SLOT_POSITIONS_NORTH = {
            new Vec3(0.20, 1, 0.50),
            new Vec3(0.50, 1, 0.50),
            new Vec3(0.80, 1, 0.50)
    };
    private static final Vec3[] SLOT_POSITIONS_EAST = {
            new Vec3(0.50, 1, 0.20),
            new Vec3(0.50, 1, 0.50),
            new Vec3(0.50, 1, 0.80)
    };
    public static final Vec3[] SLOT_POSITIONS_SOUTH = {
            new Vec3(0.80, 1, 0.50),
            new Vec3(0.50, 1, 0.50),
            new Vec3(0.20, 1, 0.50)
    };
    private static final Vec3[] SLOT_POSITIONS_WEST = {
            new Vec3(0.50, 1, 0.80),
            new Vec3(0.50, 1, 0.50),
            new Vec3(0.50, 1, 0.20)
    };


    private final BlockEntityRendererProvider.Context context;

    public CarpenterBenchBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

    @Override
    public CarpenterBenchBlockEntityRenderState createRenderState() {
        return new CarpenterBenchBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(CarpenterBenchBlockEntity blockEntity, CarpenterBenchBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        for (int slot = 0; slot < state.items.size(); slot++) {
            state.items.set(slot, blockEntity.getItem(slot).copy());
        }
        state.facing = blockEntity.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);
    }

    @Override
    public void submit(CarpenterBenchBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        for (int slot = 0; slot < state.items.size(); slot++) {
            var stack = state.items.get(slot);
            if (stack.isEmpty()) continue;

            ItemStackRenderState itemState = new ItemStackRenderState();
            context.itemModelResolver().updateForTopItem(itemState, stack, ItemDisplayContext.FIXED, null, null, 0);

            Vec3 position = switch (state.facing){
                case SOUTH -> SLOT_POSITIONS_SOUTH[slot];
                case WEST -> SLOT_POSITIONS_WEST[slot];
                case EAST -> SLOT_POSITIONS_EAST[slot];
                default -> SLOT_POSITIONS_NORTH[slot];
            };
            poseStack.pushPose();
            poseStack.translate(position.x, position.y, position.z);
            poseStack.scale(0.5f, 0.5f, 0.5f);
            poseStack.mulPose(Axis.XP.rotationDegrees(90));
            itemState.submit(
                    poseStack,
                    submitNodeCollector,
                    state.lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    0
            );
            poseStack.popPose();
        }
    }
}

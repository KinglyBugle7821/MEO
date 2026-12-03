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
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.block.entity.StumpBlockEntity;
import net.numerikal.meo.client.renderer.renderstates.StumpBlockEntityRenderState;
import org.jspecify.annotations.Nullable;

public class StumpBlockEntityRenderer implements BlockEntityRenderer<StumpBlockEntity, StumpBlockEntityRenderState> {
    private static final Vec3 A = new Vec3(1d/6, 1d, 5d/6);
    private static final Vec3 B = new Vec3(0.5, 1d, 5d/6);
    private static final Vec3 C = new Vec3(5d/6, 1d, 5d/6);

    private static final Vec3 D = new Vec3(1d/6, 1d, 0.5d);
    private static final Vec3 E = new Vec3(0.5d, 1d, 0.5d);
    private static final Vec3 F = new Vec3(5d/6, 1d, 0.5d);

    private static final Vec3 G = new Vec3(1d/6, 1d, 1d/6);
    private static final Vec3 H = new Vec3(0.5d, 1d, 1d/6);
    private static final Vec3 I = new Vec3(5d/6, 1d, 1d/6);

    private static final Vec3[] SLOT_POSITIONS_NORTH = {
            I, H, G,
            F, E, D,
            C, B, A
    };
    private static final Vec3[] SLOT_POSITIONS_EAST = {
            C, F, I,
            B, E, H,
            A, D, G
    };
    private static final Vec3[] SLOT_POSITIONS_SOUTH = {
            A, B, C,
            D, E, F,
            G, H, I
    };
    private static final Vec3[] SLOT_POSITIONS_WEST = {
            G, D, A,
            H, E, B,
            I, F, C
    };

    private final BlockEntityRendererProvider.Context context;

    public StumpBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

    @Override
    public StumpBlockEntityRenderState createRenderState() {
        return new StumpBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(StumpBlockEntity blockEntity, StumpBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        if (blockEntity.getLevel() != null) {
            state.lightCoords = LightCoordsUtil.getLightCoords(blockEntity.getLevel(), blockEntity.getBlockPos().above());
        }
        for (int slot = 0; slot < state.items.size(); slot++) {
            state.items.set(slot, blockEntity.getItem(slot).copy());
        }
    }

    @Override
    public void submit(StumpBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        for (int slot = 0; slot < state.items.size(); slot++) {
            var stack = state.items.get(slot);
            if (stack.isEmpty()) continue;

            ItemStackRenderState itemState = new ItemStackRenderState();
            context.itemModelResolver().updateForTopItem(itemState, stack, ItemDisplayContext.FIXED, null, null, 0);

            Vec3 position = getPosition(state, camera, slot);

            poseStack.pushPose();
            poseStack.translate(position.x, position.y, position.z);
            poseStack.scale(0.5f, 0.5f, 0.5f);
            if (!(stack.getItem() instanceof BlockItem)) poseStack.mulPose(Axis.XP.rotationDegrees(90));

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

    private static Vec3 getPosition(
            StumpBlockEntityRenderState state,
            CameraRenderState camera,
            int slot
    ) {
        Vec3 blockCenter = new Vec3(
                state.blockPos.getX() + 0.5,
                state.blockPos.getY(),
                state.blockPos.getZ() + 0.5
        );

        Vec3 relativePos = camera.pos.subtract(blockCenter);

        if (Math.abs(relativePos.x) > Math.abs(relativePos.z)) {
            return relativePos.x > 0
                    ? SLOT_POSITIONS_EAST[slot]
                    : SLOT_POSITIONS_WEST[slot];
        } else {
            return relativePos.z > 0
                    ? SLOT_POSITIONS_SOUTH[slot]
                    : SLOT_POSITIONS_NORTH[slot];
        }
    }
}

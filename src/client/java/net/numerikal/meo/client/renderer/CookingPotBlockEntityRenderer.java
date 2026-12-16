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
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.block.entity.CookingPotBlockEntity;
import net.numerikal.meo.client.renderer.renderstates.CookingPotBlockEntityRenderState;
import org.jspecify.annotations.Nullable;

public class CookingPotBlockEntityRenderer implements BlockEntityRenderer<CookingPotBlockEntity, CookingPotBlockEntityRenderState> {
    private static final Vec3[] SLOT_POSITIONS = {
            new Vec3(0.4, 0.5, 0.30),
            new Vec3(0.33, 0.5, 0.45),
            new Vec3(0.4, 0.5, 0.65),

            new Vec3(0.66, 0.5, 0.25),
            new Vec3(0.55, 0.5, 0.45),
            new Vec3(0.7, 0.5, 0.65)
    };

    private final BlockEntityRendererProvider.Context context;

    public CookingPotBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

    @Override
    public CookingPotBlockEntityRenderState createRenderState() {
        return new CookingPotBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(CookingPotBlockEntity blockEntity, CookingPotBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        for (int slot = 0; slot < state.items.size(); slot++) {
            state.items.set(slot, blockEntity.getItem(slot).copy());
        }
    }

    @Override
    public void submit(CookingPotBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        for (int slot = 0; slot < state.items.size(); slot++) {
            var stack = state.items.get(slot);
            if (stack.isEmpty()) continue;

            ItemStackRenderState itemState = new ItemStackRenderState();
            context.itemModelResolver().updateForTopItem(itemState, stack, ItemDisplayContext.FIXED, null, null, 0);

            Vec3 position = SLOT_POSITIONS[slot];
            poseStack.pushPose();
            poseStack.translate(position.x, position.y, position.z);
            poseStack.scale(0.25f, 0.25f, 0.25f);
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

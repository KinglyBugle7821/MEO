package net.numerikal.meo.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.block.entity.CookingPotBlockEntity;
import net.numerikal.meo.client.renderer.renderstates.CookingPotBlockEntityRenderState;
import org.jspecify.annotations.Nullable;

public class CookingPotBlockEntityRenderer implements BlockEntityRenderer<CookingPotBlockEntity, CookingPotBlockEntityRenderState> {
    private static final SpriteId WATER_SPRITE = new SpriteId(
            Identifier.fromNamespaceAndPath("minecraft", "textures/atlas/blocks.png"),
            Identifier.withDefaultNamespace( "block/water_still")
    );
    private static final float MIN_X = 3.2f / 16, MAX_X = 12.8f / 16;
    private static final float MIN_Z = 3.2f / 16, MAX_Z = 12.8f / 16;
    private static final float BOTTOM = 1.0f / 16, MAX_HEIGHT = 10.5f / 16;

    private static final Vec3[] SLOT_POSITIONS = {
            new Vec3(0.4, 0.1, 0.30),
            new Vec3(0.33, 0.1, 0.45),
            new Vec3(0.4, 0.1, 0.65),

            new Vec3(0.66, 0.1, 0.25),
            new Vec3(0.55, 0.1, 0.45),
            new Vec3(0.7, 0.1, 0.65)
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
        state.waterAmount = Math.clamp(blockEntity.waterAmount, 0, CookingPotBlockEntity.MAX_WATER_AMOUNT);
    }

    @Override
    public void submit(CookingPotBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.waterAmount > 0) {
            TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager().get(WATER_SPRITE);
            float top = BOTTOM + (MAX_HEIGHT - BOTTOM) * state.waterAmount / CookingPotBlockEntity.MAX_WATER_AMOUNT;
            collector.submitCustomGeometry(poseStack, WATER_SPRITE.renderType(RenderTypes::entityTranslucent),
                    (pose, vertices) -> renderWater(pose, vertices, sprite, top, state.lightCoords));
        }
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
                    collector,
                    state.lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    0
            );
            poseStack.popPose();
        }
    }
    private static void renderWater(PoseStack.Pose pose, VertexConsumer out, TextureAtlasSprite sprite, float top, int light) {
        float u0 = sprite.getU0(), u1 = sprite.getU1(), v0 = sprite.getV0(), v1 = sprite.getV1();
        // Top surface
        quad(pose, out, light, new float[][]{{MIN_X,top,MIN_Z},{MIN_X,top,MAX_Z},{MAX_X,top,MAX_Z},{MAX_X,top,MIN_Z}},
                new float[][]{{u0,v0},{u0,v1},{u1,v1},{u1,v0}}, 0, 1, 0);
        // Four sides, mapped to the animated still-water sprite.
        quad(pose, out, light, new float[][]{{MIN_X,BOTTOM,MIN_Z},{MAX_X,BOTTOM,MIN_Z},{MAX_X,top,MIN_Z},{MIN_X,top,MIN_Z}}, new float[][]{{u0,v1},{u1,v1},{u1,v0},{u0,v0}}, 0,0,-1);
        quad(pose, out, light, new float[][]{{MAX_X,BOTTOM,MAX_Z},{MIN_X,BOTTOM,MAX_Z},{MIN_X,top,MAX_Z},{MAX_X,top,MAX_Z}}, new float[][]{{u0,v1},{u1,v1},{u1,v0},{u0,v0}}, 0,0,1);
        quad(pose, out, light, new float[][]{{MIN_X,BOTTOM,MAX_Z},{MIN_X,BOTTOM,MIN_Z},{MIN_X,top,MIN_Z},{MIN_X,top,MAX_Z}}, new float[][]{{u0,v1},{u1,v1},{u1,v0},{u0,v0}}, -1,0,0);
        quad(pose, out, light, new float[][]{{MAX_X,BOTTOM,MIN_Z},{MAX_X,BOTTOM,MAX_Z},{MAX_X,top,MAX_Z},{MAX_X,top,MIN_Z}}, new float[][]{{u0,v1},{u1,v1},{u1,v0},{u0,v0}}, 1,0,0);
    }

    private static void quad(PoseStack.Pose pose, VertexConsumer out, int light, float[][] p, float[][] uv, float nx, float ny, float nz) {
        for (int i = 0; i < 4; i++)
            out.addVertex(pose, p[i][0], p[i][1], p[i][2])
                    .setColor(0,190,255,255)
                    .setUv(uv[i][0],uv[i][1])
                    .setUv1(0,0)
                    .setLight(light)
                    .setNormal(pose,nx,ny,nz);
    }
}

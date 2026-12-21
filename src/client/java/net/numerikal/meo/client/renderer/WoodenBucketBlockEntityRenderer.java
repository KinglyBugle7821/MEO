package net.numerikal.meo.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.block.entity.WoodenBucketBlockEntity;
import net.numerikal.meo.client.renderer.renderstates.WoodenBucketBlockEntityRenderState;
import org.jspecify.annotations.Nullable;

public class WoodenBucketBlockEntityRenderer implements BlockEntityRenderer<WoodenBucketBlockEntity, WoodenBucketBlockEntityRenderState> {
    public WoodenBucketBlockEntityRenderer(BlockEntityRendererProvider.Context context) {}

    private static final SpriteId WATER_SPRITE = new SpriteId(
            Identifier.fromNamespaceAndPath("minecraft", "textures/atlas/blocks.png"),
            Identifier.withDefaultNamespace( "block/water_still")
    );
    private static final float MIN_X = 3f / 16, MAX_X = 13f / 16;
    private static final float MIN_Z = 3f / 16, MAX_Z = 13f / 16;
    private static final float BOTTOM = 1.0f / 16, MAX_HEIGHT = 11f / 16;


    @Override
    public WoodenBucketBlockEntityRenderState createRenderState() {
        return new WoodenBucketBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(WoodenBucketBlockEntity blockEntity, WoodenBucketBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        state.waterAmount = Math.clamp(blockEntity.waterAmount, 0, WoodenBucketBlockEntity.MAX_WATER_AMOUNT);
    }

    @Override
    public void submit(WoodenBucketBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.waterAmount <= 0) return;
        TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager().get(WATER_SPRITE);
        float top = BOTTOM + (MAX_HEIGHT - BOTTOM) * state.waterAmount / WoodenBucketBlockEntity.MAX_WATER_AMOUNT;
        collector.submitCustomGeometry(poseStack, WATER_SPRITE.renderType(RenderTypes::entityTranslucent),
                (pose, vertices) -> renderWater(pose, vertices, sprite, top, state.lightCoords));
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

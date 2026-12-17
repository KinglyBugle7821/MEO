package net.numerikal.meo.client.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.numerikal.meo.client.renderer.CoughCameraShake;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public class CoughCameraMixin {
    @Shadow
    protected void setRotation(float yaw, float pitch) {}

    @org.spongepowered.asm.mixin.Unique
    private float meo$originalYaw;
    @org.spongepowered.asm.mixin.Unique
    private float meo$originalPitch;

    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void meo$applyCoughShake(CameraRenderState state, float partialTick, CallbackInfo ci) {
        float intensity = CoughCameraShake.intensity(partialTick);
        if (intensity == 0.0F) return;

        Camera camera = (Camera) (Object) this;
        meo$originalYaw = camera.yRot();
        meo$originalPitch = camera.xRot();
        setRotation(meo$originalYaw, meo$originalPitch - 0.9F * intensity);
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void meo$restoreCameraRotation(CameraRenderState state, float partialTick, CallbackInfo ci) {
        if (CoughCameraShake.intensity(partialTick) == 0.0F) return;
        setRotation(meo$originalYaw, meo$originalPitch);
        state.pos = state.pos.add(0.0, CoughCameraShake.bounce(partialTick), 0.0);
    }
}

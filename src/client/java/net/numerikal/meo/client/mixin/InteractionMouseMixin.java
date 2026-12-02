package net.numerikal.meo.client.mixin;

import net.minecraft.client.MouseHandler;
import net.numerikal.meo.client.managers.interaction.ClientInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class InteractionMouseMixin {
    @Inject(method = "onMove", at = @At("HEAD"), cancellable = true)
    private void morsEstOptio$lockCamera(long window, double x, double y, CallbackInfo callbackInfo) {
        if (ClientInteractionManager.shouldLockCamera()) callbackInfo.cancel();
    }
}

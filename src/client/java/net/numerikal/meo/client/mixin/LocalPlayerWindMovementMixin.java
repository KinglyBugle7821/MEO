package net.numerikal.meo.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.numerikal.meo.client.movement.ClientWindPrediction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LocalPlayerWindMovementMixin {
    @Inject(
            method = "handleRelativeFrictionAndCalculateMovement(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;moveRelative(FLnet/minecraft/world/phys/Vec3;)V",
                    shift = At.Shift.AFTER
            )
    )
    private void meo$addLocalWindAcceleration(Vec3 input, float blockFriction, CallbackInfoReturnable<Vec3> cir) {
        if ((Object) this != Minecraft.getInstance().player || !(((Object) this) instanceof LocalPlayer player)) {
            return;
        }

        Vec3 windDelta = ClientWindPrediction.accelerationDelta(player, blockFriction);
        if (windDelta.lengthSqr() > 0.0) {
            player.setDeltaMovement(player.getDeltaMovement().add(windDelta));
        }
    }

    @Inject(
            method = "handleRelativeFrictionAndCalculateMovement(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;",
            at = @At("TAIL")
    )
    private void meo$syncWindAfterCollision(Vec3 input, float blockFriction, CallbackInfoReturnable<Vec3> cir) {
        if ((Object) this instanceof LocalPlayer player && (Object) this == Minecraft.getInstance().player) {
            ClientWindPrediction.afterMovement(player);
        }
    }
}

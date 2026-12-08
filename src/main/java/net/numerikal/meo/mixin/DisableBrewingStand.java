package net.numerikal.meo.mixin;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.CartographyTableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BrewingStandBlock.class)
public class DisableBrewingStand {
    @Inject(method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    protected void disableOnUse (CallbackInfoReturnable<InteractionResult> cir){
        cir.setReturnValue(InteractionResult.PASS);
    }
}

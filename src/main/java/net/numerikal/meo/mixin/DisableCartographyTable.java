package net.numerikal.meo.mixin;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CartographyTableBlock.class)
public class DisableCartographyTable {
    @Inject(method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    protected void disableOnUse (CallbackInfoReturnable<InteractionResult> cir){
        cir.setReturnValue(InteractionResult.PASS);
    }
}

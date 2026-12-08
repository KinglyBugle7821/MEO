package net.numerikal.meo.mixin;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.SmithingTableBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SmithingTableBlock.class)
public class DisableSmithingTable {
    @Inject(method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    protected void disableOnUse (CallbackInfoReturnable<InteractionResult> cir){
        cir.setReturnValue(InteractionResult.PASS);
    }
}

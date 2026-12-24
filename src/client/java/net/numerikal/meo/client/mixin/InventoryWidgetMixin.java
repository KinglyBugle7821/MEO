package net.numerikal.meo.client.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.numerikal.meo.client.screen.widget.NutritionWheelWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractRecipeBookScreen.class)
public abstract class InventoryWidgetMixin {
    @Shadow
    protected abstract ScreenPosition getRecipeBookButtonPosition();

    @Inject(method = "init()V", at = @At("TAIL"))
    private void addWidget(CallbackInfo ci){
        ScreenPosition button = getRecipeBookButtonPosition();
        NutritionWheelWidget nutritionWheelWidget = new NutritionWheelWidget(
                button.x() + 22,
                button.y() - 11
        );
        ((ScreenWidgetInvoker) this).meo$addRenderableWidget(nutritionWheelWidget);
    }
}


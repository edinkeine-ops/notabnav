package com.nicely.notabnav.client.mixin;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenMixin {

    @Inject(method = "changeFocus", at = @At("HEAD"), cancellable = true)
    private void notabnav$disableInventoryFocus(CallbackInfo ci) {
        if ((Object) this instanceof AbstractContainerScreen<?>) {
            ci.cancel();
        }
    }

    @Inject(method = "setInitialFocus()V", at = @At("HEAD"), cancellable = true)
    private void notabnav$noInitialFocus(CallbackInfo ci) {
        if ((Object) this instanceof AbstractContainerScreen<?>) {
            ci.cancel();
        }
    }
}

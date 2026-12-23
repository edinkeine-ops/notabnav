package com.nicely.notabnav.client.mixin;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public abstract class ScreenMixin {

    /**
     * Verhindert TAB-Fokusnavigation in Inventaren,
     * ohne die Taste selbst abzufangen.
     */
    @Inject(method = "createTabEvent", at = @At("HEAD"), cancellable = true)
    private void notabnav$disableTabFocus(
            boolean forward,
            CallbackInfoReturnable<Object> cir
    ) {
        if ((Object) this instanceof AbstractContainerScreen<?>) {
            cir.setReturnValue(null);
        }
    }

    /**
     * Verhindert automatischen Slot-Fokus beim Öffnen.
     */
    @Inject(method = "setInitialFocus()V", at = @At("HEAD"), cancellable = true)
    private void notabnav$noInitialFocus(CallbackInfo ci) {
        if ((Object) this instanceof AbstractContainerScreen<?>) {
            ci.cancel();
        }
    }
}

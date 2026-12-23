package com.nicely.notabnav.client.mixin;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public abstract class ScreenMixin {

    /** Prevents TAB from moving keyboard focus between inventory slots. */
    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void notabnav$ignoreTabNavigation(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof AbstractContainerScreen<?> && event.key() == 258) {
            // Return false so the screen does not consume TAB as a focus-navigation action.
            cir.setReturnValue(false);
        }
    }

    /** Prevents the inventory from selecting/focusing a slot immediately when it opens. */
    @Inject(method = "setInitialFocus()V", at = @At("HEAD"), cancellable = true)
    private void notabnav$noInitialFocus(CallbackInfo ci) {
        if ((Object) this instanceof AbstractContainerScreen<?>) {
            ci.cancel();
        }
    }
}

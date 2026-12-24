package com.nicely.notabnav.client.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {

    @Shadow
    private boolean checkHotbarSwap(Predicate<KeyMapping> matches);

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void notabnav$handleTabOffhand(
            KeyEvent event,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (event.key() == GLFW.GLFW_KEY_TAB
                && checkHotbarSwap(keyMapping -> keyMapping.matches(event))) {
            cir.setReturnValue(true);
        }
    }
}

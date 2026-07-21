package com.toolpr.rdpfix.mixin.client;

import com.mojang.blaze3d.platform.Window;
import com.toolpr.rdpfix.RdpFixCommon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseMixin {
    @Shadow @Final private Minecraft minecraft;
    @Shadow private double xpos;
    @Shadow private double ypos;
    @Shadow private double accumulatedDX;
    @Shadow private double accumulatedDY;

    @Shadow public abstract boolean isMouseGrabbed();

    @Inject(method = "onMove", at = @At("HEAD"), cancellable = true)
    private void onMove(long window, double x, double y, CallbackInfo ci) {
        if (RdpFixCommon.rdpFixEnabled && this.minecraft.isWindowActive() && this.isMouseGrabbed()) {
            Window win = this.minecraft.getWindow();
            // Calculate center of the window
            double centerX = win.getWidth() / 2.0;
            double centerY = win.getHeight() / 2.0;
            
            // Calculate delta from center
            double dx = x - centerX;
            double dy = y - centerY;

            // If there is movement
            if (dx != 0 || dy != 0) {
                this.accumulatedDX += dx;
                this.accumulatedDY += dy;
                
                // Force reset cursor to center
                GLFW.glfwSetCursorPos(window, centerX, centerY);
                
                // Update internal state to center to prevent drift
                this.xpos = centerX;
                this.ypos = centerY;
            }
            
            // Cancel original logic to prevent interference
            ci.cancel();
        }
    }
}

package com.gtnh.dynamictexturendisabler.mixins.early;

import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.client.renderer.texture.TextureManager;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.gtnh.dynamictexturendisabler.Config;

@Mixin(value = TextureManager.class, priority = 1000)
public abstract class MixinTextureManager {

    @Redirect(
        method = "tick()V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/texture/ITickable;tick()V"),
        require = 1)
    private void gtnhdtd$updateTickableTextureIfEnabled(ITickable tickable) {
        if (Config.animationEnabled) {
            tickable.tick();
        }
    }
}

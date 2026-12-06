package com.gtnh.dynamictexturendisabler.mixins.early;

import java.util.List;

import net.minecraft.client.renderer.texture.TextureMap;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.gtnh.dynamictexturendisabler.Config;

@Mixin(value = TextureMap.class, priority = 1000)
public abstract class MixinTextureMap {

    @Redirect(
        method = "loadTextureAtlas(Lnet/minecraft/client/resources/IResourceManager;)V",
        at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 0),
        require = 1)
    private boolean gtnhdtd$addAnimatedSpriteIfEnabled(List animatedSprites, Object sprite) {
        return Config.animationEnabled && animatedSprites.add(sprite);
    }
}

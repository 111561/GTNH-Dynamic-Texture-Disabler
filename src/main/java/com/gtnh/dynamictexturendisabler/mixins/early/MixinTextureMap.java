package com.gtnh.dynamictexturendisabler.mixins.early;

import com.gtnewhorizon.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.texture.TextureMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collections;
import java.util.Iterator;

@Mixin(value = TextureMap.class, priority = 1000)
public abstract class MixinTextureMap {

    @ModifyExpressionValue(
        method = "updateAnimations()V",
        at = @At(
            value = "INVOKE",
            target = "Ljava/util/List;iterator()Ljava/util/Iterator;"
        )
    )
    private Iterator<?> gtnhdtd$disableAnimationIterator(Iterator<?> original) {
        return Collections.emptyList().iterator();
    }
}

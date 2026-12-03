package com.gtnh.dynamictexturendisabler.mixins;

import javax.annotation.Nonnull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    DISABLE_TEXTURE_ANIMATIONS(
        new MixinBuilder().setPhase(Phase.EARLY)
            .addClientMixins("MixinTextureMap", "MixinTextureManager"));

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Nonnull
    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}

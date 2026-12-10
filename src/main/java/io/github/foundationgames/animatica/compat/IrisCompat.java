package io.github.foundationgames.animatica.compat;

//? if >=26.3 {
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
//?} else {
/*import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
*///?}
//? if >=26.4 {
/*import net.minecraft.client.renderer.texture.TextureHandle;
*///?} else if >=26.3 {
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.backend.opengl.GlTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
//?} else {
/*import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
*///?}
import io.github.foundationgames.animatica.Animatica;
import io.github.foundationgames.animatica.animation.AnimatedTexture;
import io.github.foundationgames.animatica.animation.AnimationLoader;
import net.irisshaders.iris.pbr.TextureTracker;
import net.irisshaders.iris.pbr.loader.PBRTextureLoader;
import net.irisshaders.iris.pbr.loader.PBRTextureLoaderRegistry;
import net.irisshaders.iris.pbr.loader.SimplePBRLoader;
import net.irisshaders.iris.pbr.texture.PBRType;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jetbrains.annotations.Nullable;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum IrisCompat {;
    //? if <26.4 {
    private static @Nullable MethodHandle trackByGpuTexture;
    //?}

    public static void init() {
        PBRTextureLoaderRegistry.INSTANCE.register(AnimatedTexture.class, new AnimatedTexturePBRLoader()::loadAnimated);

        //? if <26.4 {
        try {
            trackByGpuTexture = MethodHandles.publicLookup().findVirtual(TextureTracker.class, "trackTexture",
                    MethodType.methodType(void.class, GpuTexture.class, AbstractTexture.class));
        } catch (NoSuchMethodException | IllegalAccessException e) {
            trackByGpuTexture = null;
        }
        //?}
    }

    public static void trackTexture(AnimatedTexture texture) {
        //? if >=26.4 {
        /*TextureTracker.INSTANCE.trackTexture(texture.textureResources.texture(), texture);
        *///?} else {
        if (trackByGpuTexture != null) {
            try {
                trackByGpuTexture.invoke(TextureTracker.INSTANCE, texture.getTexture(), (AbstractTexture) texture);
            } catch (Throwable e) {
                Animatica.LOG.error("Failed to track animated texture with Iris", e);
            }
        } else if (texture.getTexture() instanceof GlTexture glTexture) {
            TextureTracker.INSTANCE.trackTexture(glTexture.glId(), texture);
        }
        //?}
    }

    //? if >=26.4 {
    /*private record SharedTexture(TextureHandle source) implements TextureHandle {
        @Override
        public GpuTextureView textureView() {
            return source.textureView();
        }

        @Override
        public GpuSampler sampler() {
            return source.sampler();
        }
    }
    *///?} else {
    private static class SharedTexture extends AbstractTexture {
        private final AbstractTexture source;

        private SharedTexture(AbstractTexture source) {
            this.source = source;
        }

        @Override
        public GpuTexture getTexture() {
            return source.getTexture();
        }

        @Override
        public GpuTextureView getTextureView() {
            return source.getTextureView();
        }

        @Override
        public GpuSampler getSampler() {
            return source.getSampler();
        }

        @Override
        public void close() {
        }
    }
    //?}

    private static class AnimatedTexturePBRLoader extends SimplePBRLoader {
        public void loadAnimated(AnimatedTexture texture, ResourceManager resources, PBRTextureLoader.PBRTextureConsumer consumer) {
            var normal = loadPBRTexture(texture.targetId, resources, PBRType.NORMAL);
            if (normal != null) {
                consumer.acceptNormalTexture(normal);
            }

            var specular = loadPBRTexture(texture.targetId, resources, PBRType.SPECULAR);
            if (specular != null) {
                consumer.acceptSpecularTexture(specular);
            }
        }

        //? if >=26.4 {
        /*private @Nullable TextureHandle loadPBRTexture(Identifier targetId, ResourceManager resources, PBRType type) {
        *///?} else {
        private @Nullable AbstractTexture loadPBRTexture(Identifier targetId, ResourceManager resources, PBRType type) {
        //?}
            var animId = AnimationLoader.INSTANCE.getAnimationId(targetId.withPath(type::appendSuffix));
            if (animId != null) {
                return new SharedTexture(Minecraft.getInstance().getTextureManager().getTexture(animId));
            }

            return createPBRTexture(targetId, resources, type);
        }
    }
}

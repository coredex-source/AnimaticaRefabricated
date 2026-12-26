package io.github.foundationgames.animatica.animation;

import com.google.common.hash.Hashing;
import com.mojang.blaze3d.platform.NativeImage;
import io.github.foundationgames.animatica.Animatica;
import io.github.foundationgames.animatica.util.exception.PropertyParseException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

public final class PackIconLoader {
    public static final PackIconLoader INSTANCE = new PackIconLoader();

    private final Map<String, Optional<AnimatedTexture>> icons = new HashMap<>();

    private PackIconLoader() {
    }

    public @Nullable Identifier getIcon(Pack pack) {
        if (!Animatica.CONFIG.animatedTextures) {
            return null;
        }
        return this.icons.computeIfAbsent(pack.getId(), id -> load(pack)).map(icon -> icon.targetId).orElse(null);
    }

    private static Optional<AnimatedTexture> load(Pack pack) {
        //? if >=26.3 {
        try (var files = pack.openMetadata()) {
        //?} else {
        /*try (var files = pack.open()) {
        *///?}
            ResourceProvider resources = id -> Optional.ofNullable(files.getRootResource(id.getPath())).map(file -> new Resource(null, file));
            var iconId = Animatica.id("pack_icon/" + Hashing.sha256().hashUnencodedChars(pack.getId()));
            var iconFile = Animatica.id("pack.png");
            var anims = new ArrayList<AnimationMeta>();

            for (int i = 0; ; i++) {
                var source = Animatica.id("pack_anim" + i + ".png");
                var file = Animatica.id("pack_anim" + i + ".properties");
                if (resources.getResource(source).isEmpty() || resources.getResource(file).isEmpty()) {
                    break;
                }

                try (var stream = resources.open(file)) {
                    var ppt = new Properties();
                    ppt.load(stream);
                    ppt.setProperty("from", source.toString());
                    ppt.setProperty("to", iconId.toString());
                    anims.add(AnimationMeta.of(file, ppt));
                } catch (PropertyParseException e) {
                    Animatica.LOG.error("Pack {}: {}", pack.getId(), e.getMessage());
                }
            }

            if (anims.isEmpty() || resources.getResource(iconFile).isEmpty()) {
                return Optional.empty();
            }

            try (var stream = resources.open(iconFile)) {
                var icon = new AnimatedTexture(iconId, resources, anims, new TextureContents(NativeImage.read(stream), null));
                icon.register(iconId);
                return Optional.of(icon);
            }
        } catch (Exception e) {
            Animatica.LOG.warn("Failed to load animated icon from pack {}", pack.getId(), e);
            return Optional.empty();
        }
    }

    //? if >=26.4 {
    /*public void tick() {
        this.icons.values().forEach(icon -> icon.ifPresent(AnimatedTexture::tick));
    }

    *///?}
    public void close() {
        this.icons.values().forEach(icon -> icon.ifPresent(texture -> {
            texture.close();
            Minecraft.getInstance().getTextureManager().release(texture.targetId);
        }));
        this.icons.clear();
    }
}

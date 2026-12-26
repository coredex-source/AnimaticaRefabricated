package io.github.foundationgames.animatica.mixin;

//? if >=26.3 {
import com.mojang.renderpearl.api.textures.GpuTextureView;
//?} else {
/*import com.mojang.blaze3d.textures.GpuTextureView;
*///?}
import io.github.foundationgames.animatica.animation.AnimationLoader;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerSkinRenderCache.RenderInfo.class)
public class PlayerSkinRenderInfoMixin {
    @Shadow
    @Final
    private PlayerSkin playerSkin;

    @Shadow
    private @Nullable GpuTextureView textureView;

    @Inject(method = "textureView", at = @At("HEAD"))
    private void animatica$refreshAnimatedSkin(CallbackInfoReturnable<GpuTextureView> cir) {
        boolean closed = this.textureView != null && this.textureView.isClosed();
        if (closed || AnimationLoader.INSTANCE.getAnimationId(this.playerSkin.body().texturePath()) != null) {
            this.textureView = null;
        }
    }
}

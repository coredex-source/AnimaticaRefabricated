package io.github.foundationgames.animatica.mixin;

import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
//? if <26.2 {
/*import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
*///?}

@Mixin(SkyRenderer.class)
public class SkyRendererMixin {
    //? if <26.2 {
    /*@Shadow
    @Final
    private static Identifier END_SKY_LOCATION;

    @Redirect(method = "renderEndSky", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/SkyRenderer;endSkyTexture:Lnet/minecraft/client/renderer/texture/AbstractTexture;"))
    private AbstractTexture animatica$getLoadedEndSky(SkyRenderer renderer) {
        return Minecraft.getInstance().getTextureManager().getTexture(END_SKY_LOCATION);
    }
    *///?}
}

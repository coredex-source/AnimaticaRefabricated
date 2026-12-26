package io.github.foundationgames.animatica.mixin;

import io.github.foundationgames.animatica.animation.PackIconLoader;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.repository.Pack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PackSelectionScreen.class)
public class PackSelectionScreenMixin {
    @Inject(method = "getPackIcon", at = @At("RETURN"), cancellable = true)
    private void animatica$replaceWithAnimatedIcon(Pack pack, CallbackInfoReturnable<Identifier> cir) {
        var icon = PackIconLoader.INSTANCE.getIcon(pack);
        if (icon != null) {
            cir.setReturnValue(icon);
        }
    }

    @Inject(method = {"reload", "onClose"}, at = @At("RETURN"))
    private void animatica$closeAnimatedIcons(CallbackInfo ci) {
        PackIconLoader.INSTANCE.close();
    }
}

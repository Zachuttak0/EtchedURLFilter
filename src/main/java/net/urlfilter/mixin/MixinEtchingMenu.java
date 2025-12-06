package net.urlfilter.mixin;

import net.urlfilter.URLWhitelistConfig;
import gg.moonflower.etched.common.menu.EtchingMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EtchingMenu.class, remap = false)
public class MixinEtchingMenu {

    @Shadow
    private String url;

    @Inject(method = "setUrl", at = @At("HEAD"), cancellable = true, remap = false)
    private void onSetUrl(String string, CallbackInfo ci) {
        System.out.println("============ ETCHING MENU SET URL CALLED ============");
        System.out.println("URL being set: " + string);

        if (string != null && !string.isEmpty() && !URLWhitelistConfig.isUrlAllowed(string)) {
            System.out.println("BLOCKED NON-WHITELISTED URL IN ETCHING MENU: " + string);
            ci.cancel();
        } else {
            System.out.println("URL allowed or empty, proceeding");
        }
    }
}
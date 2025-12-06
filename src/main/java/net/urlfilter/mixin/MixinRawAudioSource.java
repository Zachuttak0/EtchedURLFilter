package net.urlfilter.mixin;

import net.urlfilter.URLWhitelistConfig;
import gg.moonflower.etched.api.sound.source.RawAudioSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.net.URL;

@Mixin(value = RawAudioSource.class, remap = false)
public class MixinRawAudioSource {

    @Inject(method = "<init>", at = @At("HEAD"), cancellable = true, remap = false)
    private void onInit(URL url, CallbackInfo ci) {
        System.out.println("============ RAW MIXIN CALLED ============");
        if (url != null) {
            System.out.println("Checking URL: " + url);
            if (!URLWhitelistConfig.isUrlAllowed(url.toString())) {
                System.out.println("BLOCKED NON-WHITELISTED URL: " + url);
                throw new IllegalArgumentException("URL not whitelisted: " + url);
            }
        }
    }
}
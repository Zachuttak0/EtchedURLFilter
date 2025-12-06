package net.urlfilter.mixin;

import net.urlfilter.URLWhitelistConfig;
import gg.moonflower.etched.api.sound.source.StreamingAudioSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.net.URL;

@Mixin(value = StreamingAudioSource.class, remap = false)
public class MixinStreamingAudioSource {

    @Inject(method = "<init>", at = @At("HEAD"), cancellable = true, remap = false)
    private void onInit(URL[] urls, CallbackInfo ci) {
        System.out.println("============ STREAMING MIXIN CALLED ============");
        if (urls != null) {
            for (URL url : urls) {
                if (url != null) {
                    System.out.println("Checking URL: " + url);
                    if (!URLWhitelistConfig.isUrlAllowed(url.toString())) {
                        System.out.println("BLOCKED NON-WHITELISTED URL: " + url);
                        throw new IllegalArgumentException("URL not whitelisted: " + url);
                    }
                }
            }
        }
    }
}
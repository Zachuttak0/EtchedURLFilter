package net.urlfilter;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(URLFilterMod.MODID)
public class URLFilterMod {
    public static final String MODID = "etchedurlfilter";
    private static final Logger LOGGER = LogUtils.getLogger();

    public URLFilterMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::commonSetup);
        
        // Initialize config
        URLWhitelistConfig.init();
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Etched URL Filter initialized!");
        LOGGER.info("Loaded {} whitelisted URLs", URLWhitelistConfig.getWhitelistedUrls().size());
    }
}
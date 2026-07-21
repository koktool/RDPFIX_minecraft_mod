package com.toolpr.rdpfix;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RdpFixFabric implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(RdpFixCommon.MOD_ID);

    @Override
    public void onInitialize() {
        RdpFixCommon.init();
        LOGGER.info("RDP Fix (Fabric) initialized");
    }
}

package com.rayane.iwb;

import net.fabricmc.api.ModInitializer;

public class IwbMod implements ModInitializer {
    public static final String MOD_ID = "iwb";
    @Override
    public void onInitialize() {

        ModBlocks.init();
    }
}

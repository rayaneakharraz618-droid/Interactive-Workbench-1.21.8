package com.rayane.iwb;

import net.fabricmc.api.ModInitializer;

public class InteractiveWorkbench implements ModInitializer {
    public static final String MODID = "iwb";

    @Override
    public void onInitialize() {
        ModBlocks.init();
        ModBlockEntities.register();
    }
}

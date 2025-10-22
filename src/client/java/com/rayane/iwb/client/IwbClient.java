package com.rayane.iwb.client;

import com.rayane.iwb.ModBlockEntities;
import com.rayane.iwb.client.InteractiveWorkbenchRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class IwbClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("✅ IwbClient initialized — registering renderer...");
        BlockEntityRendererFactories.register(
                ModBlockEntities.INTERACTIVE_WORKBENCH,
                InteractiveWorkbenchRenderer::new
        );
    }
}

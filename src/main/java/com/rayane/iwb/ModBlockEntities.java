package com.rayane.iwb;

import com.rayane.iwb.InteractiveWorkbenchBlockEntity;
import com.rayane.iwb.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {

    public static final BlockEntityType<InteractiveWorkbenchBlockEntity> INTERACTIVE_WORKBENCH =
            Registry.register(
                    Registries.BLOCK_ENTITY_TYPE,
                    Identifier.of("iwb", "interactive_workbench"),
                    FabricBlockEntityTypeBuilder
                            .create(InteractiveWorkbenchBlockEntity::new, ModBlocks.INTERACTIVE_WORKBENCH)
                            .build()
            );

    public static void register() {
        System.out.println("✅ ModBlockEntities registered successfully!");
    }
}

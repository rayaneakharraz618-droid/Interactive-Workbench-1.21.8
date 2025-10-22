package com.rayane.iwb.client;

import com.rayane.iwb.InteractiveWorkbenchBlockEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class InteractiveWorkbenchRenderer implements BlockEntityRenderer<InteractiveWorkbenchBlockEntity> {

    private final ItemRenderer itemRenderer;

    public InteractiveWorkbenchRenderer(BlockEntityRendererFactory.Context ctx) {
        this.itemRenderer = ctx.getItemRenderer();
    }

    @Override
    public void render(InteractiveWorkbenchBlockEntity entity, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers,
                       int light, int overlay, Vec3d cameraPos) {

        World world = entity.getWorld();
        if (world == null) return;

        // Debug
        // System.out.println("Rendering IWB items...");

        // Render all 9 grid items
        for (int i = 0; i < 9; i++) {
            ItemStack stack = entity.getStack(i);
            if (stack.isEmpty()) continue;

            matrices.push();

            double x = (i % 3) / 3.0 + 0.166;
            double z = (i / 3) / 3.0 + 0.166;

            matrices.translate(x, 1.02, z);
            matrices.scale(0.25f, 0.25f, 0.25f);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((world.getTime() + tickDelta) * 2));

            itemRenderer.renderItem(stack, net.minecraft.item.ItemDisplayContext.GROUND,
                    light, overlay, matrices, vertexConsumers, world, 0);

            matrices.pop();
        }
    }
}

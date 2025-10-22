package com.rayane.iwb.client;

import com.rayane.iwb.InteractiveWorkbenchBlockEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemDisplayContext;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.MathHelper;

public class InteractiveWorkbenchRenderer implements BlockEntityRenderer<InteractiveWorkbenchBlockEntity> {

    private final ItemRenderer itemRenderer;

    public InteractiveWorkbenchRenderer(BlockEntityRendererFactory.Context ctx) {
        this.itemRenderer = ctx.getItemRenderer();
    }

    @Override
    public void render(InteractiveWorkbenchBlockEntity entity, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers,
                       int light, int overlay) {

        if (entity == null || entity.getWorld() == null) return;

        ItemStack[] grid = entity.getInventory();
        if (grid != null) {
            for (int i = 0; i < grid.length; i++) {
                ItemStack stack = grid[i];
                if (stack.isEmpty()) continue;

                int gx = i % 3;
                int gz = i / 3;
                double x = 0.25 + gx * 0.25;
                double z = 0.25 + gz * 0.25;
                double y = 1.01;

                matrices.push();
                matrices.translate(x, y, z);

                float rotation = (entity.getWorld().getTime() + tickDelta) % 360;
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation));
                matrices.scale(0.35f, 0.35f, 0.35f);

                itemRenderer.renderItem(
                        stack,
                        ItemDisplayContext.GROUND,
                        light,
                        overlay,
                        matrices,
                        vertexConsumers,
                        entity.getWorld(),
                        0
                );

                matrices.pop();
            }
        }

        ItemStack result = entity.getResult();
        if (!result.isEmpty()) {
            matrices.push();
            matrices.translate(0.5, 1.3 + MathHelper.sin((entity.getWorld().getTime() + tickDelta) / 10f) * 0.05, 0.5);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((entity.getWorld().getTime() + tickDelta) * 4));
            matrices.scale(0.5f, 0.5f, 0.5f);

            itemRenderer.renderItem(
                    result,
                    ItemDisplayContext.GROUND,
                    light,
                    overlay,
                    matrices,
                    vertexConsumers,
                    entity.getWorld(),
                    0
            );

            matrices.pop();
        }
    }
}

package com.rayane.iwb;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class InteractiveWorkbenchBlock extends BlockWithEntity {

    public static final MapCodec<InteractiveWorkbenchBlock> CODEC = createCodec(InteractiveWorkbenchBlock::new);

    public InteractiveWorkbenchBlock(AbstractBlock.Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new InteractiveWorkbenchBlockEntity(pos, state);
    }

    // ✅ Called when player right-clicks the block with an item
    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world,
                                         BlockPos pos, PlayerEntity player, Hand hand,
                                         BlockHitResult hit) {

        if (world.isClient) return ActionResult.SUCCESS;

        Direction face = hit.getSide();
        Vec3d localHit = hit.getPos().subtract(pos.getX(), pos.getY(), pos.getZ());

        // Only interact with top face
        if (face != Direction.UP) return ActionResult.PASS;

        if (!(world.getBlockEntity(pos) instanceof InteractiveWorkbenchBlockEntity be))
            return ActionResult.PASS;

        int slot = getGridSlot(localHit.x, localHit.z);
        if (slot != -1) {
            be.handleClick(player, slot);
        }

        return ActionResult.SUCCESS;
    }

    // ✅ Handle clicking when no item is held

    protected ActionResult onUseWithoutItem(BlockState state, World world, BlockPos pos,
                                            PlayerEntity player, BlockHitResult hit) {

        if (world.isClient) return ActionResult.SUCCESS;

        if (!(world.getBlockEntity(pos) instanceof InteractiveWorkbenchBlockEntity be))
            return ActionResult.PASS;

        Vec3d localHit = hit.getPos().subtract(pos.getX(), pos.getY(), pos.getZ());
        int slot = getGridSlot(localHit.x, localHit.z);
        if (slot != -1) {
            be.handleClick(player, slot);

        }

        return ActionResult.SUCCESS;
    }

    // ✅ The missing method — calculates which 3x3 slot was clicked
    private int getGridSlot(double x, double z) {
        int gridX = (int) (x * 3.0);
        int gridZ = (int) (z * 3.0);
        if (gridX < 0 || gridX > 2 || gridZ < 0 || gridZ > 2) return -1;
        return gridZ * 3 + gridX; // slot index 0–8
    }
}

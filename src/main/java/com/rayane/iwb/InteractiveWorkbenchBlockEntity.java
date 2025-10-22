package com.rayane.iwb;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class InteractiveWorkbenchBlockEntity extends BlockEntity {
    private final DefaultedList<ItemStack> items = DefaultedList.ofSize(9, ItemStack.EMPTY);

    public InteractiveWorkbenchBlockEntity(BlockPos pos, BlockState state) {
        super(com.rayane.iwb.ModBlockEntities.INTERACTIVE_WORKBENCH, pos, state);
    }

    public DefaultedList<ItemStack> getItems() {
        return items;
    }

    public void handleClick(PlayerEntity player, int slot) {
        if (slot < 0 || slot >= items.size()) return;

        ItemStack held = player.getMainHandStack();
        ItemStack slotStack = items.get(slot);

        if (held.isEmpty() && !slotStack.isEmpty()) {
            // Take the item from the grid
            player.getInventory().insertStack(slotStack.copy());
            items.set(slot, ItemStack.EMPTY);
        } else if (!held.isEmpty() && slotStack.isEmpty()) {
            // Place one item in the grid
            ItemStack newStack = held.copyWithCount(1);
            items.set(slot, newStack);
            held.decrement(1);
        }

        markDirty();
        if (!world.isClient) {
            sync();
        }
    }

    public void sync() {
        if (world instanceof World w && !w.isClient) {
            w.updateListeners(pos, getCachedState(), getCachedState(), 3);
        }
    }
}

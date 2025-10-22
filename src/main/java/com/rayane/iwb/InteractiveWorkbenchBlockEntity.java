package com.rayane.iwb;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.component.ItemContainerContents;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;

public class InteractiveWorkbenchBlockEntity extends BlockEntity {
    private DefaultedList<ItemStack> items = DefaultedList.ofSize(9, ItemStack.EMPTY);

    public InteractiveWorkbenchBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.INTERACTIVE_WORKBENCH, pos, state);
    }

    public ItemStack getStack(int slot) {
        return items.get(slot);
    }

    public void setStack(int slot, ItemStack stack) {
        items.set(slot, stack);
        markDirty();
    }

    public void handleClick(PlayerEntity player, int slot) {
        ItemStack held = player.getMainHandStack();
        ItemStack slotStack = getStack(slot);

        if (slotStack.isEmpty() && !held.isEmpty()) {
            ItemStack newStack = held.split(1);
            setStack(slot, newStack);
        } else if (!slotStack.isEmpty()) {
            player.getInventory().insertStack(slotStack);
            setStack(slot, ItemStack.EMPTY);
        }
    }

    // ✅ 1.21.8 saving and loading system (no WrapperLookup)
    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        nbt.put("Items", ItemContainerContents.fromStacks(items).toNbt());
    }

    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        if (nbt.contains("Items")) {
            items = DefaultedList.ofSize(9, ItemStack.EMPTY);
            ItemContainerContents.readNbt(nbt.getCompound("Items"))
                    .copyTo(items, 9);
        }
    }
}

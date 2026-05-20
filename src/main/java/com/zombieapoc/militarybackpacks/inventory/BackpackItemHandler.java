package com.zombieapoc.militarybackpacks.inventory;

import com.zombieapoc.militarybackpacks.item.BackpackItem;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BackpackItemHandler implements ICapabilityProvider {
    private final ItemStackHandler itemHandler;
    private final LazyOptional<ItemStackHandler> optional;

    public BackpackItemHandler(ItemStack stack, int slots) {
        this.itemHandler = new ItemStackHandler(slots) {
            @Override
            protected void onContentsChanged(int slot) {
                super.onContentsChanged(slot);
                CompoundTag nbt = stack.getOrCreateTag();
                nbt.put("Inventory", this.serializeNBT());
            }

            @Override
            public boolean isItemValid(int slot, @NotNull ItemStack stackToInsert) {
                return !(stackToInsert.getItem() instanceof BackpackItem) && super.isItemValid(slot, stackToInsert);
            }
        };

        if (stack.hasTag() && stack.getTag().contains("Inventory")) {
            this.itemHandler.deserializeNBT(stack.getTag().getCompound("Inventory"));
        }

        this.optional = LazyOptional.of(() -> this.itemHandler);
    }

    @NotNull
    @Override
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return optional.cast();
        }
        return LazyOptional.empty();
    }
}
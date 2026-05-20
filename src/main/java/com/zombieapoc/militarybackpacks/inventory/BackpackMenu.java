package com.zombieapoc.militarybackpacks.inventory;

import com.zombieapoc.militarybackpacks.item.BackpackItem;
import com.zombieapoc.militarybackpacks.setup.ModMenus;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.SlotItemHandler;

public class BackpackMenu extends AbstractContainerMenu {
    private final int backpackSlots;
    private final ItemStack backpackStack;

    public BackpackMenu(int windowId, Inventory playerInventory, int slots) {
        super(ModMenus.BACKPACK_MENU.get(), windowId);
        this.backpackSlots = slots;
        this.backpackStack = findBackpack(playerInventory);

        if (this.backpackStack != null) {
            this.backpackStack.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(handler -> {
                int rows = backpackSlots / 9;
                for (int j = 0; j < rows; ++j) {
                    for (int k = 0; k < 9; ++k) {
                        this.addSlot(new SlotItemHandler(handler, k + j * 9, 8 + k * 18, 18 + j * 18) {
                            @Override
                            public boolean mayPlace(ItemStack stack) {
                                return !(stack.getItem() instanceof BackpackItem);
                            }
                        });
                    }
                }
            });
        }

        addPlayerInventory(playerInventory);
    }

    private ItemStack findBackpack(Inventory playerInventory) {
        ItemStack mainHand = playerInventory.player.getMainHandItem();
        if (mainHand.getItem() instanceof BackpackItem && ((BackpackItem) mainHand.getItem()).getSlots() == backpackSlots) return mainHand;
        ItemStack offHand = playerInventory.player.getOffhandItem();
        if (offHand.getItem() instanceof BackpackItem && ((BackpackItem) offHand.getItem()).getSlots() == backpackSlots) return offHand;
        return null;
    }

    private void addPlayerInventory(Inventory playerInventory) {
        int rows = backpackSlots / 9;
        int yOffset = 18 + rows * 18 + 14; 

        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, yOffset + i * 18));
            }
        }

        for (int k = 0; k < 9; ++k) {
            this.addSlot(new Slot(playerInventory, k, 8 + k * 18, yOffset + 58));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return backpackStack != null && !backpackStack.isEmpty() && player.getInventory().contains(backpackStack);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < this.backpackSlots) {
                if (!this.moveItemStackTo(itemstack1, this.backpackSlots, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(itemstack1, 0, this.backpackSlots, false)) {
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemstack;
    }

    @Override
    public void clicked(int slotId, int dragType, ClickType clickTypeIn, Player player) {
        if (slotId >= 0 && slotId < this.slots.size()) {
            Slot slot = this.slots.get(slotId);
            if (slot != null && slot.getItem().getItem() instanceof BackpackItem) {
                return; 
            }
        }
        if (clickTypeIn == ClickType.SWAP && dragType >= 0 && dragType < 9) {
            ItemStack swapStack = player.getInventory().getItem(dragType);
            if (swapStack.getItem() instanceof BackpackItem) {
                return;
            }
        }
        super.clicked(slotId, dragType, clickTypeIn, player);
    }
    
    public int getBackpackSlots() {
        return backpackSlots;
    }
}
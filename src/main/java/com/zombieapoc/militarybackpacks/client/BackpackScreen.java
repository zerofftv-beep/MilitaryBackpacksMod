package com.zombieapoc.militarybackpacks.client;

import com.zombieapoc.militarybackpacks.MilitaryBackpacks;
import com.zombieapoc.militarybackpacks.inventory.BackpackMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class BackpackScreen extends AbstractContainerScreen<BackpackMenu> {
    private ResourceLocation texture;

    public BackpackScreen(BackpackMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        int rows = menu.getBackpackSlots() / 9;
        
        if (rows == 1) {
            texture = new ResourceLocation(MilitaryBackpacks.MOD_ID, "textures/gui/backpack_9.png");
            this.imageHeight = 132;
        } else if (rows == 2) {
            texture = new ResourceLocation(MilitaryBackpacks.MOD_ID, "textures/gui/backpack_18.png");
            this.imageHeight = 150;
        } else if (rows == 3) {
            texture = new ResourceLocation(MilitaryBackpacks.MOD_ID, "textures/gui/backpack_27.png");
            this.imageHeight = 168;
        } else {
            texture = new ResourceLocation(MilitaryBackpacks.MOD_ID, "textures/gui/backpack_36.png");
            this.imageHeight = 186;
        }
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(texture, x, y, 0, 0, this.imageWidth, this.imageHeight);
    }
}
package com.redfu.fornalhas.client;

import com.redfu.fornalhas.FornalhaMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class FornalhaScreen extends AbstractContainerScreen<FornalhaMenu> {
    public FornalhaScreen(FornalhaMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 166);
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int x = leftPos, y = topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF12162A);
        graphics.fill(x, y, x + imageWidth, y + 1, 0xFFFFCD3C);
        graphics.fill(x, y, x + 1, y + imageHeight, 0xFFFFCD3C);
        graphics.fill(x, y + imageHeight - 1, x + imageWidth, y + imageHeight, 0xFFFFCD3C);
        graphics.fill(x + imageWidth - 1, y, x + imageWidth, y + imageHeight, 0xFFFFCD3C);
        slot(graphics, x + 56, y + 17);
        slot(graphics, x + 56, y + 53);
        slot(graphics, x + 116, y + 35);
        for (int row = 0; row < 4; row++)
            for (int col = 0; col < 9; col++)
                slot(graphics, x + 8 + col * 18, y + 84 + row * 18 + (row == 3 ? 4 : 0));
        // chama
        int burn = menu.data.get(2), burnTotal = Math.max(1, menu.data.get(3));
        int flame = Math.max(0, Math.min(14, burn * 14 / burnTotal));
        graphics.fill(x + 57, y + 36 + (14 - flame), x + 71, y + 50, 0xFFFF7B00);
        // seta progresso
        int progress = menu.data.get(0), total = Math.max(1, menu.data.get(1));
        int arrow = Math.max(0, Math.min(24, progress * 24 / total));
        graphics.fill(x + 80, y + 35, x + 80 + arrow, y + 41, 0xFFFFCD3C);
        super.extractContents(graphics, mouseX, mouseY, partialTick);
    }

    private void slot(GuiGraphicsExtractor graphics, int sx, int sy) {
        graphics.fill(sx - 1, sy - 1, sx + 17, sy + 17, 0xFF788CBE);
        graphics.fill(sx, sy, sx + 16, sy + 16, 0xFF262C42);
    }
}

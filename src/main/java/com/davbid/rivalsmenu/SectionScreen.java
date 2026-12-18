package com.davbid.rivalsmenu;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class SectionScreen extends Screen {

    private final String section;

    public SectionScreen(String section) {
        super(Component.literal(section));
        this.section = section;
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        this.renderBackground(graphics);

        int centerX = this.width / 2;

        graphics.drawCenteredString(
            this.font,
            section,
            centerX,
            30,
            0xFFAA55FF
        );

        if (section.equals("Инвентарь")) {
            renderInventory(graphics);
        } else if (section.equals("Магазин")) {
            renderShop(graphics);
        } else if (section.equals("Подарки")) {
            graphics.drawCenteredString(
                font, "Подарки игрокам",
                centerX, 80, 0xFFFFFFFF
            );
        } else if (section.equals("Таблица лидеров")) {
            graphics.drawCenteredString(
                font, "Таблица лидеров",
                centerX, 80, 0xFFFFFFFF
            );
        } else if (section.equals("Настройки")) {
            graphics.drawCenteredString(
                font, "Настройки Rivals Menu",
                centerX, 80, 0xFFFFFFFF
            );
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void renderInventory(GuiGraphics graphics) {
        int centerX = width / 2;

        graphics.drawCenteredString(
            font, "ТВОИ ПРЕДМЕТЫ",
            centerX, 65, 0xFFFFFFFF
        );

        for (int i = 0; i < 20; i++) {
            int x = centerX - 100 + (i % 5) * 42;
            int y = 90 + (i / 5) * 42;

            graphics.fill(
                x, y, x + 36, y + 36,
                0xFF39304D
            );
        }
    }

    private void renderShop(GuiGraphics graphics) {
        int centerX = width / 2;

        graphics.drawCenteredString(
            font, "МАГАЗИН",
            centerX, 65, 0xFFFFFFFF
        );

        graphics.drawCenteredString(
            font, "Товары появятся после настройки магазина",
            centerX, 100, 0xFFAAAAAA
        );
    }
}

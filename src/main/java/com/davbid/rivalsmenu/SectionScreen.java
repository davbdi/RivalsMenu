package com.davbid.rivalsmenu;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;

public class SectionScreen extends Screen {

    private final String section;

    public SectionScreen(String section) {
        super(Component.literal(section));
        this.section = section;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        graphics.drawCenteredString(
            this.font,
            "RIVALS MENU",
            centerX,
            centerY - 45,
            0xFFAA55FF
        );

        graphics.drawCenteredString(
            this.font,
            section,
            centerX,
            centerY - 15,
            0xFFFFFFFF
        );

        graphics.drawCenteredString(
            this.font,
            "Раздел находится в разработке",
            centerX,
            centerY + 15,
            0xFFAAAAAA
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }
}

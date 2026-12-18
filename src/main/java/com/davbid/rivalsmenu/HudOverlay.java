package com.davbid.rivalsmenu;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = RivalsMenu.MOD_ID,
    value = Dist.CLIENT
)
public class HudOverlay {

    @SubscribeEvent
    public static void render(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null || mc.options.hideGui) {
            return;
        }

        GuiGraphics gui = event.getGuiGraphics();

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        String[] buttons = {
            "Инвентарь [I]",
            "Магазин [K]",
            "Подарки [P]",
            "Топ [M]",
            "Настройки [J]"
        };

        int buttonWidth = 78;
        int buttonHeight = 22;
        int gap = 5;

        int totalWidth = buttons.length * buttonWidth
                + (buttons.length - 1) * gap;

        int startX = (screenWidth - totalWidth) / 2;
        int y = screenHeight - 60;

        for (int i = 0; i < buttons.length; i++) {
            int x = startX + i * (buttonWidth + gap);

            gui.fill(
                x, y,
                x + buttonWidth, y + buttonHeight,
                0xDD211A35
            );

            gui.fill(
                x, y,
                x + buttonWidth, y + 2,
                0xFF9B55FF
            );

            int textWidth = mc.font.width(buttons[i]);

            gui.drawString(
                mc.font,
                buttons[i],
                x + (buttonWidth - textWidth) / 2,
                y + 8,
                0xFFFFFFFF,
                false
            );
        }
    }
}

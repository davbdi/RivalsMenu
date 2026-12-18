package com.davbid.rivalsmenu;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = RivalsMenu.MOD_ID,
    value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class HudOverlay {

    @SubscribeEvent
    public static void render(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null || mc.screen != null) return;

        GuiGraphics g = event.getGuiGraphics();

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        int size = 30;
        int gap = 7;
        int totalWidth = size * 5 + gap * 4;

        int startX = (screenWidth - totalWidth) / 2;
        int y = screenHeight - 42;

        boolean[] visible = {
            HudSettings.showInventory,
            HudSettings.showShop,
            HudSettings.showGifts,
            HudSettings.showLeaderboard,
            HudSettings.showSettings
        };

        String[] symbols = {"I", "$", "G", "★", "⚙"};

        int x = startX;

        for (int i = 0; i < 5; i++) {
            if (!visible[i]) continue;

            g.fill(x, y, x + size, y + size, 0xFF21172F);
            g.fill(x + 2, y + 2, x + size - 2, y + size - 2, 0xFF493263);

            g.drawCenteredString(
                mc.font,
                symbols[i],
                x + size / 2,
                y + 10,
                0xFFFFFFFF
            );

            x += size + gap;
        }
    }
}

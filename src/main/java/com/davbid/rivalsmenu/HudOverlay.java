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

        if (mc.player == null || mc.screen != null) {
            return;
        }

        GuiGraphics graphics = event.getGuiGraphics();

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        String[] names = {
            "Инвентарь [I]",
            "Магазин [K]",
            "Подарки [P]",
            "Топ [M]",
            "Настройки [J]"
        };

        boolean[] visible = {
            HudSettings.showInventory,
            HudSettings.showShop,
            HudSettings.showGifts,
            HudSettings.showLeaderboard,
            HudSettings.showSettings
        };

        int x = 8;
        int y = screenHeight - 30;

        for (int i = 0; i < names.length; i++) {
            if (!visible[i]) continue;

            int width = mc.font.width(names[i]) + 14;

            graphics.fill(x, y, x + width, y + 22, 0xDD39245C);
            graphics.drawCenteredString(
                mc.font,
                names[i],
                x + width / 2,
                y + 7,
                0xFFFFFFFF
            );

            x += width + 5;
        }
    }
}

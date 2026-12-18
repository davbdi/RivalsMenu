package com.davbid.rivalsmenu;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = RivalsMenu.MOD_ID,
    value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class HudClickHandler {

    @SubscribeEvent
    public static void onMouseClick(ScreenEvent.MouseButtonPressed.Pre event) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null || mc.screen != null) return;

        double mouseX = event.getMouseX();
        double mouseY = event.getMouseY();

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        int size = 36;
        int gap = 8;

        boolean[] visible = {
            HudSettings.showInventory,
            HudSettings.showShop,
            HudSettings.showGifts,
            HudSettings.showLeaderboard,
            HudSettings.showSettings
        };

        int count = 0;
        for (boolean show : visible) {
            if (show) count++;
        }

        int totalWidth = count * size + Math.max(0, count - 1) * gap;
        int x = (screenWidth - totalWidth) / 2;
        int y = screenHeight - 48;

        for (int i = 0; i < visible.length; i++) {
            if (!visible[i]) continue;

            if (mouseX >= x && mouseX <= x + size &&
                mouseY >= y && mouseY <= y + size) {

                String section = switch (i) {
                    case 0 -> "Инвентарь";
                    case 1 -> "Магазин";
                    case 2 -> "Подарки";
                    case 3 -> "Таблица лидеров";
                    default -> "Настройки";
                };

                mc.setScreen(new SectionScreen(section));
                event.setCanceled(true);
                return;
            }

            x += size + gap;
        }
    }
}

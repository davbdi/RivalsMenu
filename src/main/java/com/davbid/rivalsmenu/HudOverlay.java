package com.davbid.rivalsmenu;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = RivalsMenu.MOD_ID,
    value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class HudOverlay {

    private static final ResourceLocation[] ICONS = {
        new ResourceLocation("rivalsmenu", "textures/gui/inventory_backpack.png"),
        new ResourceLocation("rivalsmenu", "textures/gui/shop_basket.png"),
        new ResourceLocation("rivalsmenu", "textures/gui/gifts_box.png"),
        new ResourceLocation("rivalsmenu", "textures/gui/leaderboard_trophy.png"),
        new ResourceLocation("rivalsmenu", "textures/gui/settings_gear.png")
    };

    @SubscribeEvent
    public static void render(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null || mc.screen != null) return;

        var graphics = event.getGuiGraphics();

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

        for (int i = 0; i < ICONS.length; i++) {
            if (!visible[i]) continue;

            graphics.fill(
                x - 2, y - 2,
                x + size + 2, y + size + 2,
                0xCC252525
            );

            graphics.blit(
                ICONS[i],
                x, y,
                0, 0,
                size, size,
                64, 64
            );

            x += size + gap;
        }
    }
}

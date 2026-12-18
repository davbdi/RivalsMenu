package com.davbid.rivalsmenu;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
    modid = RivalsMenu.MOD_ID,
    value = Dist.CLIENT
)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {

        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null || mc.screen != null) return;

        if (KeyBindings.INVENTORY.consumeClick()) {
            mc.setScreen(new SectionScreen("Инвентарь"));
        }

        if (KeyBindings.SHOP.consumeClick()) {
            mc.setScreen(new SectionScreen("Магазин"));
        }

        if (KeyBindings.GIFTS.consumeClick()) {
            mc.setScreen(new SectionScreen("Подарки"));
        }

        if (KeyBindings.LEADERBOARD.consumeClick()) {
            mc.setScreen(new SectionScreen("Таблица лидеров"));
        }

        if (KeyBindings.SETTINGS.consumeClick()) {
            mc.setScreen(new SectionScreen("Настройки"));
        }
    }
}

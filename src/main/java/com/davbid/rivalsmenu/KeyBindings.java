package com.davbid.rivalsmenu;

import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(
    modid = RivalsMenu.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.MOD,
    value = net.minecraftforge.api.distmarker.Dist.CLIENT
)
public class KeyBindings {

    public static KeyMapping INVENTORY;
    public static KeyMapping SHOP;
    public static KeyMapping GIFTS;
    public static KeyMapping LEADERBOARD;
    public static KeyMapping SETTINGS;

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        INVENTORY = new KeyMapping(
            "key.rivalsmenu.inventory",
            GLFW.GLFW_KEY_I,
            "key.categories.rivalsmenu"
        );

        SHOP = new KeyMapping(
            "key.rivalsmenu.shop",
            GLFW.GLFW_KEY_K,
            "key.categories.rivalsmenu"
        );

        GIFTS = new KeyMapping(
            "key.rivalsmenu.gifts",
            GLFW.GLFW_KEY_P,
            "key.categories.rivalsmenu"
        );

        LEADERBOARD = new KeyMapping(
            "key.rivalsmenu.leaderboard",
            GLFW.GLFW_KEY_M,
            "key.categories.rivalsmenu"
        );

        SETTINGS = new KeyMapping(
            "key.rivalsmenu.settings",
            GLFW.GLFW_KEY_J,
            "key.categories.rivalsmenu"
        );

        event.register(INVENTORY);
        event.register(SHOP);
        event.register(GIFTS);
        event.register(LEADERBOARD);
        event.register(SETTINGS);
    }
}

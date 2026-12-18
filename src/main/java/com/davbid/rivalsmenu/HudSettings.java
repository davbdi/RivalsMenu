package com.davbid.rivalsmenu;

public class HudSettings {
    public static boolean showInventory = true;
    public static boolean showShop = true;
    public static boolean showGifts = true;
    public static boolean showLeaderboard = true;
    public static boolean showSettings = true;

    public static void toggle(String button) {
        switch (button) {
            case "inventory" -> showInventory = !showInventory;
            case "shop" -> showShop = !showShop;
            case "gifts" -> showGifts = !showGifts;
            case "leaderboard" -> showLeaderboard = !showLeaderboard;
            case "settings" -> showSettings = !showSettings;
        }
    }
}

package com.davbid.rivalsmenu;

import java.util.UUID;
import java.util.HashMap;
import java.util.Map;

public class PlayerData {
    private static final Map<UUID, Integer> balances = new HashMap<>();

    public static int getBalance(UUID player) {
        return balances.getOrDefault(player, 0);
    }

    public static void setBalance(UUID player, int amount) {
        balances.put(player, Math.max(0, amount));
    }

    public static boolean spend(UUID player, int amount) {
        int balance = getBalance(player);

        if (amount < 0 || balance < amount) {
            return false;
        }

        balances.put(player, balance - amount);
        return true;
    }

    public static void add(UUID player, int amount) {
        if (amount > 0) {
            balances.put(player, getBalance(player) + amount);
        }
    }
}

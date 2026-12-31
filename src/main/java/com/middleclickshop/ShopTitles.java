package com.middleclickshop;

import java.util.regex.Pattern;

public final class ShopTitles {
    private static final Pattern FORMATTING = Pattern.compile("§.");
    private static final Pattern UPGRADES = Pattern.compile("upgrade|\\btraps?\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern ITEM_SHOP = Pattern.compile(
            "shop|quick buy|^(blocks|melee|armor|tools|ranged|potions|utility|rotating items)$", Pattern.CASE_INSENSITIVE);

    private ShopTitles() {
    }

    public static boolean matches(String title, boolean itemShop, boolean upgrades) {
        String plain = FORMATTING.matcher(title).replaceAll("").trim();
        return UPGRADES.matcher(plain).find() ? upgrades : itemShop && ITEM_SHOP.matcher(plain).find();
    }
}

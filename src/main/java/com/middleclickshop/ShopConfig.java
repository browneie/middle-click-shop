package com.middleclickshop;

import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class ShopConfig extends Config {

    public static final ShopConfig INSTANCE = new ShopConfig();

    @Switch(title = "Item Shop", description = "Replace left click with middle click in item shops, on any server.")
    public static boolean itemShop = true;

    @Switch(title = "Diamond Upgrades", description = "Replace left click with middle click in the upgrades and traps menus, on any server.")
    public static boolean upgrades = true;

    private ShopConfig() {
        super("middleclickshop.json", "Middle Click Shop", Category.QOL);
    }
}

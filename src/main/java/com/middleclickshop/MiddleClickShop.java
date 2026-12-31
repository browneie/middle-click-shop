package com.middleclickshop;

import net.fabricmc.api.ClientModInitializer;

public class MiddleClickShop implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ShopConfig.INSTANCE.preload();
    }
}

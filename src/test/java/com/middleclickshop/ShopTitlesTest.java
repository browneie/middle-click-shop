package com.middleclickshop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShopTitlesTest {
    @ParameterizedTest
    @ValueSource(strings = {"Item Shop", "Shop", "§8§lITEM SHOP", "Quick Buy", "Blocks", "Rotating Items"})
    void itemShops(String title) {
        assertTrue(ShopTitles.matches(title, true, false));
        assertFalse(ShopTitles.matches(title, false, true));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Diamond Upgrades", "Upgrades & Traps", "§bTeam Upgrades", "Upgrade Shop", "Queue a trap"})
    void upgrades(String title) {
        assertTrue(ShopTitles.matches(title, false, true));
        assertFalse(ShopTitles.matches(title, true, false));
    }

    @Test
    void otherMenus() {
        for (String title : new String[]{"Chest", "Ender Chest", "Inventory", "Team Tracker", "Building Blocks"}) {
            assertFalse(ShopTitles.matches(title, true, true), title);
        }
    }
}

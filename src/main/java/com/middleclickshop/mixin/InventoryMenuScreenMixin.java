package com.middleclickshop.mixin;

import com.middleclickshop.ShopConfig;
import com.middleclickshop.ShopTitles;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.game.inventory.ChestScreen;
import net.minecraft.client.gui.screen.game.inventory.InventoryMenuScreen;
import net.minecraft.inventory.menu.InventoryMenu;
import net.minecraft.inventory.slot.InventorySlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryMenuScreen.class)
public abstract class InventoryMenuScreenMixin extends Screen {
    @Unique private static final int PICKUP = 0;
    @Unique private static final int CLONE = 3;
    @Unique private static final int PICKUP_ALL = 6;

    @Shadow public InventoryMenu menu;

    @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
    private void middleclickshop$useMiddleClick(InventorySlot slot, int id, int button, int action, CallbackInfo ci) {
        if (slot == null || button != 0 || action != PICKUP && action != PICKUP_ALL) return;
        if (!((Object) this instanceof ChestScreen) || minecraft.player.inventory.getCursorItem() != null) return;
        if (!ShopTitles.matches(slot.inventory.getDisplayName().getString(), ShopConfig.itemShop, ShopConfig.upgrades)) return;

        ci.cancel();
        if (action == PICKUP) {
            minecraft.interactionManager.clickSlot(menu.networkId, slot.index, 2, CLONE, minecraft.player);
        }
    }
}

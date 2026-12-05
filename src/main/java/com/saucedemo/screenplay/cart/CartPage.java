package com.saucedemo.screenplay.cart;

import net.serenitybdd.screenplay.targets.Target;

/** Locators for the shopping cart page. */
public final class CartPage {

    public static final Target CART_LIST = Target.the("cart list")
            .locatedBy(".cart_list");

    public static final Target CART_ITEM_NAMES = Target.the("cart item names")
            .locatedBy(".cart_item .inventory_item_name");

    /** Remove button of the cart line whose product name is {@code {0}}. */
    public static final Target REMOVE_BUTTON_FOR_PRODUCT = Target.the("remove button for {0}")
            .locatedBy("//div[contains(concat(' ', normalize-space(@class), ' '), ' cart_item ')]"
                    + "[.//div[contains(@class,'inventory_item_name') and normalize-space()='{0}']]//button");

    public static final Target CHECKOUT_BUTTON = Target.the("checkout button")
            .locatedBy("#checkout");

    private CartPage() {
    }
}

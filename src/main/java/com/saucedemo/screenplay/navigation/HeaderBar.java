package com.saucedemo.screenplay.navigation;

import net.serenitybdd.screenplay.targets.Target;

/** Locators for the header shown on every page after login. */
public final class HeaderBar {

    public static final Target SHOPPING_CART_LINK = Target.the("shopping cart link")
            .locatedBy(".shopping_cart_link");

    public static final Target SHOPPING_CART_BADGE = Target.the("shopping cart badge")
            .locatedBy(".shopping_cart_badge");

    private HeaderBar() {
    }
}

package com.saucedemo.screenplay.inventory;

import net.serenitybdd.screenplay.targets.Target;

/** Locators for the product catalogue (inventory) page. */
public final class InventoryPage {

    public static final Target INVENTORY_LIST = Target.the("inventory list")
            .locatedBy(".inventory_list");

    public static final Target INVENTORY_ITEM = Target.the("inventory item")
            .locatedBy(".inventory_item");

    /** Relative to an {@link #INVENTORY_ITEM}. */
    public static final String ITEM_NAME = ".inventory_item_name";

    /** Relative to an {@link #INVENTORY_ITEM}. */
    public static final String ITEM_PRICE = ".inventory_item_price";

    public static final Target SORT_DROPDOWN = Target.the("product sort dropdown")
            .locatedBy(".product_sort_container");

    /** Add/remove button of the product whose name is {@code {0}}. */
    public static final Target CART_BUTTON_FOR_PRODUCT = Target.the("cart button for {0}")
            .locatedBy("//div[contains(concat(' ', normalize-space(@class), ' '), ' inventory_item ')]"
                    + "[.//div[contains(@class,'inventory_item_name') and normalize-space()='{0}']]//button");

    private InventoryPage() {
    }
}

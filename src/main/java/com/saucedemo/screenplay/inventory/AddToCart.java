package com.saucedemo.screenplay.inventory;

import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

import java.util.List;

/** Adds one or more products to the cart from the catalogue page. */
public class AddToCart extends BaseTask {

    private final List<String> products;

    public AddToCart(List<String> products) {
        this.products = List.copyOf(products);
    }

    public static Performable theProducts(List<String> productNames) {
        return instrumented(AddToCart.class, List.copyOf(productNames));
    }

    public static Performable theProduct(String productName) {
        return theProducts(List.of(productName));
    }

    @Override
    @Step("{0} adds #products to the cart")
    public <T extends Actor> void performAs(T actor) {
        for (String product : products) {
            Target button = InventoryPage.CART_BUTTON_FOR_PRODUCT.of(product);
            actor.attemptsTo(UiWaits.untilClickable(button), Click.on(button));
        }
    }
}

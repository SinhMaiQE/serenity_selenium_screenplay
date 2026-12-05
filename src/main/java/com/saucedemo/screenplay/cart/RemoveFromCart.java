package com.saucedemo.screenplay.cart;

import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

/** Removes a product from the cart page. */
public class RemoveFromCart extends BaseTask {

    private final String product;

    public RemoveFromCart(String product) {
        this.product = product;
    }

    public static Performable theProduct(String productName) {
        return instrumented(RemoveFromCart.class, productName);
    }

    @Override
    @Step("{0} removes #product from the cart")
    public <T extends Actor> void performAs(T actor) {
        Target button = CartPage.REMOVE_BUTTON_FOR_PRODUCT.of(product);
        actor.attemptsTo(UiWaits.untilClickable(button), Click.on(button));
    }
}

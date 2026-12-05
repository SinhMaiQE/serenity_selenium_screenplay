package com.saucedemo.screenplay.cart;

import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;

/** Leaves the cart page for the checkout flow. */
public class ProceedToCheckout extends BaseTask {

    public static Performable fromTheCart() {
        return instrumented(ProceedToCheckout.class);
    }

    @Override
    @Step("{0} proceeds to checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                UiWaits.untilClickable(CartPage.CHECKOUT_BUTTON),
                Click.on(CartPage.CHECKOUT_BUTTON)
        );
    }
}

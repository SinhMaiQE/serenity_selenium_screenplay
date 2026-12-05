package com.saucedemo.screenplay.navigation;

import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;

/** Opens the shopping cart from the header. */
public class OpenTheCart extends BaseTask {

    public static Performable fromTheHeader() {
        return instrumented(OpenTheCart.class);
    }

    @Override
    @Step("{0} opens the shopping cart")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                UiWaits.untilClickable(HeaderBar.SHOPPING_CART_LINK),
                Click.on(HeaderBar.SHOPPING_CART_LINK)
        );
    }
}

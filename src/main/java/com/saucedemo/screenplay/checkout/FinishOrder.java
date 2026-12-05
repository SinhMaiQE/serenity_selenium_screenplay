package com.saucedemo.screenplay.checkout;

import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;

/** Confirms the order on the overview page. */
public class FinishOrder extends BaseTask {

    public static Performable now() {
        return instrumented(FinishOrder.class);
    }

    @Override
    @Step("{0} finishes the order")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                UiWaits.untilClickable(CheckoutPage.FINISH_BUTTON),
                Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }
}

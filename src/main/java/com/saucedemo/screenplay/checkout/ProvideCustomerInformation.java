package com.saucedemo.screenplay.checkout;

import com.saucedemo.domain.model.CustomerInformation;
import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

/** Fills in checkout step one and continues. Blank fields are left empty (for negative tests). */
public class ProvideCustomerInformation extends BaseTask {

    private final CustomerInformation customer;

    public ProvideCustomerInformation(CustomerInformation customer) {
        this.customer = customer;
    }

    public static Performable of(CustomerInformation customer) {
        return instrumented(ProvideCustomerInformation.class, customer);
    }

    @Override
    @Step("{0} provides customer information #customer")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(UiWaits.untilVisible(CheckoutPage.FIRST_NAME));
        enterIfPresent(actor, customer.firstName(), CheckoutPage.FIRST_NAME);
        enterIfPresent(actor, customer.lastName(), CheckoutPage.LAST_NAME);
        enterIfPresent(actor, customer.postalCode(), CheckoutPage.POSTAL_CODE);
        actor.attemptsTo(Click.on(CheckoutPage.CONTINUE_BUTTON));
    }

    private static void enterIfPresent(Actor actor, String value, Target field) {
        if (!value.isBlank()) {
            actor.attemptsTo(Enter.theValue(value).into(field));
        }
    }
}

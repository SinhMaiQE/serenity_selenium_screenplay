package com.saucedemo.screenplay.checkout;

import com.saucedemo.screenplay.core.BaseQuestion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/** Validation error shown on the checkout information step. */
public class CheckoutErrorMessage extends BaseQuestion<String> {

    public static Question<String> value() {
        return new CheckoutErrorMessage();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CheckoutPage.ERROR_MESSAGE).answeredBy(actor).trim();
    }

    @Override
    public String toString() {
        return "the checkout error message";
    }
}

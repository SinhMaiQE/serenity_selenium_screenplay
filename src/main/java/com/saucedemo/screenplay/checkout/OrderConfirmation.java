package com.saucedemo.screenplay.checkout;

import com.saucedemo.screenplay.core.BaseQuestion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/** Header text of the order-complete page. */
public class OrderConfirmation extends BaseQuestion<String> {

    public static Question<String> message() {
        return new OrderConfirmation();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CheckoutPage.COMPLETE_HEADER).answeredBy(actor).trim();
    }

    @Override
    public String toString() {
        return "the order confirmation message";
    }
}

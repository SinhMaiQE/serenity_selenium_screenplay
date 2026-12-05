package com.saucedemo.screenplay.navigation;

import com.saucedemo.screenplay.core.BaseQuestion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Number shown on the cart badge; {@code 0} when the badge is absent (empty cart). */
public class CartBadge extends BaseQuestion<Integer> {

    public static Question<Integer> count() {
        return new CartBadge();
    }

    @Override
    public Integer answeredBy(Actor actor) {
        return HeaderBar.SHOPPING_CART_BADGE.resolveAllFor(actor).stream()
                .findFirst()
                .map(badge -> Integer.parseInt(badge.getText().trim()))
                .orElse(0);
    }

    @Override
    public String toString() {
        return "the cart badge count";
    }
}

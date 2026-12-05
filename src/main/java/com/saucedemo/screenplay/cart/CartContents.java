package com.saucedemo.screenplay.cart;

import com.saucedemo.screenplay.core.BaseQuestion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;

/** Names of the products currently listed on the cart page. */
public class CartContents extends BaseQuestion<List<String>> {

    public static Question<List<String>> productNames() {
        return new CartContents();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return CartPage.CART_ITEM_NAMES.resolveAllFor(actor).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    @Override
    public String toString() {
        return "the products in the cart";
    }
}

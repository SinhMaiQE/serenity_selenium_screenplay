package com.saucedemo.glue.steps;

import com.saucedemo.screenplay.cart.CartContents;
import com.saucedemo.screenplay.cart.RemoveFromCart;
import com.saucedemo.screenplay.inventory.AddToCart;
import com.saucedemo.screenplay.navigation.CartBadge;
import com.saucedemo.screenplay.navigation.OpenTheCart;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;

import java.util.ArrayList;
import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

/**
 * Cart steps. What the actor has put in the cart is kept in the actor's own
 * memory ({@value #CART_MEMORY}), so other step classes can rely on it and
 * parallel scenarios never share state.
 */
public class CartSteps {

    static final String CART_MEMORY = "products in cart";

    @Given("user has added {string} to the cart")
    @When("user adds {string} to the cart")
    public void userAddsToTheCart(String product) {
        userAddsProductsToTheCart(List.of(product));
    }

    @When("user adds the following products to the cart:")
    public void userAddsProductsToTheCart(List<String> products) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(AddToCart.theProducts(products));
        List<String> inCart = productsInCart(actor);
        inCart.addAll(products);
        actor.remember(CART_MEMORY, inCart);
    }

    @When("user opens the cart")
    public void userOpensTheCart() {
        theActorInTheSpotlight().attemptsTo(OpenTheCart.fromTheHeader());
    }

    @When("user removes {string} from the cart")
    public void userRemovesFromTheCart(String product) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(RemoveFromCart.theProduct(product));
        List<String> inCart = productsInCart(actor);
        inCart.remove(product);
        actor.remember(CART_MEMORY, inCart);
    }

    @Then("the cart badge should show {int}")
    public void theCartBadgeShouldShow(int expected) {
        theActorInTheSpotlight().should(seeThat(CartBadge.count(), equalTo(expected)));
    }

    @Then("the cart should contain the added products")
    public void theCartShouldContainTheAddedProducts() {
        Actor actor = theActorInTheSpotlight();
        // The cart lists products in the order they were added.
        actor.should(seeThat(CartContents.productNames(), equalTo(productsInCart(actor))));
    }

    static List<String> productsInCart(Actor actor) {
        List<String> remembered = actor.recall(CART_MEMORY);
        return remembered == null ? new ArrayList<>() : new ArrayList<>(remembered);
    }
}

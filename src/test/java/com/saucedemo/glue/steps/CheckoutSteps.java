package com.saucedemo.glue.steps;

import com.saucedemo.domain.model.CustomerInformation;
import com.saucedemo.screenplay.cart.ProceedToCheckout;
import com.saucedemo.screenplay.checkout.CheckoutErrorMessage;
import com.saucedemo.screenplay.checkout.FinishOrder;
import com.saucedemo.screenplay.checkout.OrderConfirmation;
import com.saucedemo.screenplay.checkout.ProvideCustomerInformation;
import com.saucedemo.screenplay.navigation.OpenTheCart;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

public class CheckoutSteps {

    @When("user checks out with the following information:")
    public void userChecksOutWith(CustomerInformation customer) {
        theActorInTheSpotlight().attemptsTo(
                OpenTheCart.fromTheHeader(),
                ProceedToCheckout.fromTheCart(),
                ProvideCustomerInformation.of(customer)
        );
    }

    @When("user completes the order")
    public void userCompletesTheOrder() {
        theActorInTheSpotlight().attemptsTo(FinishOrder.now());
    }

    @Then("user should see the order confirmation {string}")
    public void userShouldSeeTheOrderConfirmation(String expected) {
        theActorInTheSpotlight().should(seeThat(OrderConfirmation.message(), equalTo(expected)));
    }

    @Then("user should see the checkout error {string}")
    public void userShouldSeeTheCheckoutError(String expected) {
        theActorInTheSpotlight().should(seeThat(CheckoutErrorMessage.value(), equalTo(expected)));
    }
}

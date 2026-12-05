package com.saucedemo.glue.steps;

import com.saucedemo.domain.model.Product;
import com.saucedemo.domain.model.SortOption;
import com.saucedemo.screenplay.inventory.DisplayedProducts;
import com.saucedemo.screenplay.inventory.SortProducts;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class InventorySteps {

    @When("user sorts products by {sortOption}")
    public void userSortsProductsBy(SortOption option) {
        theActorInTheSpotlight().attemptsTo(SortProducts.by(option));
    }

    @Then("products should be sorted by {sortOption}")
    public void productsShouldBeSortedBy(SortOption option) {
        Actor actor = theActorInTheSpotlight();
        List<Product> displayed = actor.asksFor(DisplayedProducts.inTheCatalogue());
        actor.should(seeThat(DisplayedProducts.inTheCatalogue(), equalTo(option.sort(displayed))));
    }

    @Then("the catalogue should list {int} products")
    public void theCatalogueShouldList(int count) {
        theActorInTheSpotlight().should(seeThat(DisplayedProducts.inTheCatalogue(), hasSize(count)));
    }
}

package com.saucedemo.glue.steps;

import com.saucedemo.domain.model.UserRole;
import com.saucedemo.domain.port.CredentialsProvider;
import com.saucedemo.infrastructure.config.TestEnvironment;
import com.saucedemo.infrastructure.credentials.ConfiguredCredentialsProvider;
import com.saucedemo.screenplay.inventory.IsOnInventoryPage;
import com.saucedemo.screenplay.login.Login;
import com.saucedemo.screenplay.login.LoginErrorMessage;
import com.saucedemo.screenplay.navigation.CurrentPageTitle;
import com.saucedemo.screenplay.navigation.CurrentPath;
import com.saucedemo.screenplay.navigation.OpenTheApplication;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class LoginSteps {

    private final CredentialsProvider credentials = ConfiguredCredentialsProvider.instance();

    @Given("user opens the login page")
    public void userOpensTheLoginPage() {
        theActorInTheSpotlight().attemptsTo(OpenTheApplication.onTheLoginPage());
    }

    @Given("user is logged in as {role}")
    public void userIsLoggedInAs(UserRole role) {
        userOpensTheLoginPage();
        loginAs(role);
        userShouldBeRedirectedToInventoryPage();
    }

    @When("user logs in as {role}")
    @When("user attempts to login as {role}")
    public void loginAs(UserRole role) {
        theActorInTheSpotlight().attemptsTo(Login.with(credentials.credentialsFor(role)));
    }

    @Then("user should be redirected to the inventory page")
    public void userShouldBeRedirectedToInventoryPage() {
        theActorInTheSpotlight().should(
                seeThat(CurrentPath.value(), equalTo(TestEnvironment.expectedLandingPath())),
                seeThat(CurrentPageTitle.value(), equalTo(TestEnvironment.expectedTitle())),
                seeThat(IsOnInventoryPage.displayed(), is(true))
        );
    }

    @Then("user should see the error {string}")
    public void userShouldSeeTheError(String expectedError) {
        theActorInTheSpotlight().should(
                seeThat(LoginErrorMessage.value(), containsString(expectedError))
        );
    }
}

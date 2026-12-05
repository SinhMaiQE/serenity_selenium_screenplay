package com.saucedemo.screenplay.login;

import com.saucedemo.domain.model.UserCredentials;
import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

/** Fills in the login form and submits it. The password never appears in the report. */
public class Login extends BaseTask {

    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static Performable with(UserCredentials credentials) {
        return instrumented(Login.class, credentials.username(), credentials.password());
    }

    @Override
    @Step("{0} logs in as #username")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                UiWaits.untilVisible(LoginPage.USERNAME_INPUT),
                Enter.theValue(username).into(LoginPage.USERNAME_INPUT),
                Enter.theValue(password).into(LoginPage.PASSWORD_INPUT),
                UiWaits.untilClickable(LoginPage.LOGIN_BUTTON),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}

package com.saucedemo.screenplay.navigation;

import com.saucedemo.infrastructure.config.TestEnvironment;
import com.saucedemo.screenplay.core.BaseTask;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Open;

/** Opens the application's entry page ({@code base.url}). */
public class OpenTheApplication extends BaseTask {

    public static Performable onTheLoginPage() {
        return instrumented(OpenTheApplication.class);
    }

    @Override
    @Step("{0} opens the application")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(TestEnvironment.baseUrl()));
    }
}

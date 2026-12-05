package com.saucedemo.screenplay.core;

import com.saucedemo.infrastructure.config.TestEnvironment;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Reusable explicit waits, bounded by the environment's {@code timeout}. */
public final class UiWaits {

    private UiWaits() {
    }

    public static Performable untilVisible(Target target) {
        return WaitUntil.the(target, WebElementStateMatchers.isVisible())
                .forNoMoreThan(TestEnvironment.timeoutSeconds()).seconds();
    }

    public static Performable untilClickable(Target target) {
        return WaitUntil.the(target, WebElementStateMatchers.isClickable())
                .forNoMoreThan(TestEnvironment.timeoutSeconds()).seconds();
    }
}

package com.saucedemo.screenplay.checkout;

import net.serenitybdd.screenplay.targets.Target;

/** Locators for the checkout steps: information, overview and completion. */
public final class CheckoutPage {

    // Step one: customer information
    public static final Target FIRST_NAME = Target.the("first name").locatedBy("#first-name");
    public static final Target LAST_NAME = Target.the("last name").locatedBy("#last-name");
    public static final Target POSTAL_CODE = Target.the("postal code").locatedBy("#postal-code");
    public static final Target CONTINUE_BUTTON = Target.the("continue button").locatedBy("#continue");
    public static final Target ERROR_MESSAGE = Target.the("checkout error").locatedBy("[data-test='error']");

    // Step two: overview
    public static final Target FINISH_BUTTON = Target.the("finish button").locatedBy("#finish");
    public static final Target TOTAL_LABEL = Target.the("order total").locatedBy(".summary_total_label");

    // Complete
    public static final Target COMPLETE_HEADER = Target.the("order confirmation header")
            .locatedBy(".complete-header");

    private CheckoutPage() {
    }
}

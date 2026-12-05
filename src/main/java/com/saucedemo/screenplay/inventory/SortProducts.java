package com.saucedemo.screenplay.inventory;

import com.saucedemo.domain.model.SortOption;
import com.saucedemo.screenplay.core.BaseTask;
import com.saucedemo.screenplay.core.UiWaits;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

/** Changes the catalogue sort order. */
public class SortProducts extends BaseTask {

    private final SortOption option;

    public SortProducts(SortOption option) {
        this.option = option;
    }

    public static Performable by(SortOption option) {
        return instrumented(SortProducts.class, option);
    }

    @Override
    @Step("{0} sorts products by #option")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                UiWaits.untilVisible(InventoryPage.SORT_DROPDOWN),
                SelectFromOptions.byValue(option.value()).from(InventoryPage.SORT_DROPDOWN)
        );
    }
}

package com.saucedemo.screenplay.inventory;

import com.saucedemo.domain.model.Product;
import com.saucedemo.screenplay.core.BaseQuestion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;

/** Products listed on the catalogue page, in display order. */
public class DisplayedProducts extends BaseQuestion<List<Product>> {

    public static Question<List<Product>> inTheCatalogue() {
        return new DisplayedProducts();
    }

    @Override
    public List<Product> answeredBy(Actor actor) {
        return InventoryPage.INVENTORY_ITEM.resolveAllFor(actor).stream()
                .map(item -> new Product(
                        item.findBy(InventoryPage.ITEM_NAME).getText().trim(),
                        Product.parsePrice(item.findBy(InventoryPage.ITEM_PRICE).getText())))
                .toList();
    }

    @Override
    public String toString() {
        return "the products displayed in the catalogue";
    }
}

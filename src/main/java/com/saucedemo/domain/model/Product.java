package com.saucedemo.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

/** A product as shown in the catalogue: a name and a unit price. */
public record Product(String name, BigDecimal price) {

    public Product {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(price, "price");
    }

    /** Parses a displayed price such as {@code "$29.99"}. */
    public static BigDecimal parsePrice(String displayed) {
        return new BigDecimal(displayed.replaceAll("[^0-9.]", ""));
    }
}

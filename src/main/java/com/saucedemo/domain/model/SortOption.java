package com.saucedemo.domain.model;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Catalogue sort orders. Each option knows its visible label, the value used
 * by the UI, and how to sort products, so tests can compute the expected order.
 */
public enum SortOption {

    NAME_A_TO_Z("Name (A to Z)", "az", Comparator.comparing(Product::name)),
    NAME_Z_TO_A("Name (Z to A)", "za", Comparator.comparing(Product::name).reversed()),
    PRICE_LOW_TO_HIGH("Price (low to high)", "lohi", Comparator.comparing(Product::price)),
    PRICE_HIGH_TO_LOW("Price (high to low)", "hilo", Comparator.comparing(Product::price).reversed());

    private final String label;
    private final String value;
    private final Comparator<Product> order;

    SortOption(String label, String value, Comparator<Product> order) {
        this.label = label;
        this.value = value;
        this.order = order;
    }

    public static SortOption fromLabel(String label) {
        return Arrays.stream(values())
                .filter(option -> option.label.equalsIgnoreCase(label.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown sort option '" + label + "'. Supported: "
                                + Arrays.stream(values()).map(SortOption::label).collect(Collectors.joining(", "))));
    }

    public String label() {
        return label;
    }

    public String value() {
        return value;
    }

    /** Returns a new list with {@code products} in this option's order (stable). */
    public List<Product> sort(List<Product> products) {
        return products.stream().sorted(order).toList();
    }
}

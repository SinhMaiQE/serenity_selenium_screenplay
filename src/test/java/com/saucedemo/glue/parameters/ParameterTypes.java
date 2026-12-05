package com.saucedemo.glue.parameters;

import com.saucedemo.domain.model.CustomerInformation;
import com.saucedemo.domain.model.SortOption;
import com.saucedemo.domain.model.UserRole;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;

import java.util.Map;

/**
 * Converts Gherkin text into domain types, so step definitions receive typed
 * values instead of raw strings.
 */
public class ParameterTypes {

    /** {@code {role}}: a quoted user role, e.g. {@code "STANDARD"} or {@code "locked-out"}. */
    @ParameterType(name = "role", value = "\"([^\"]*)\"")
    public UserRole role(String value) {
        return UserRole.from(value);
    }

    /** {@code {sortOption}}: a quoted sort label, e.g. {@code "Price (low to high)"}. */
    @ParameterType(name = "sortOption", value = "\"([^\"]*)\"")
    public SortOption sortOption(String label) {
        return SortOption.fromLabel(label);
    }

    /** Table with columns firstName | lastName | postalCode. Empty cells become blank values. */
    @DataTableType
    public CustomerInformation customerInformation(Map<String, String> row) {
        return new CustomerInformation(row.get("firstName"), row.get("lastName"), row.get("postalCode"));
    }
}

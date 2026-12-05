package com.saucedemo.domain.model;

/** Customer details entered during checkout. Blank values are allowed for negative tests. */
public record CustomerInformation(String firstName, String lastName, String postalCode) {

    public CustomerInformation {
        firstName = firstName == null ? "" : firstName;
        lastName = lastName == null ? "" : lastName;
        postalCode = postalCode == null ? "" : postalCode;
    }
}

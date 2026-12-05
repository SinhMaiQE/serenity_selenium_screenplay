@cart
Feature: Shopping cart
  As a shopper
  I want to manage the products in my cart
  So that I only buy what I need

  Background:
    Given user is logged in as "STANDARD"

  @smoke @regression
  Scenario: Add a single product to the cart
    When user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1
    When user opens the cart
    Then the cart should contain the added products

  @regression
  Scenario: Add several products to the cart
    When user adds the following products to the cart:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    Then the cart badge should show 3
    When user opens the cart
    Then the cart should contain the added products

  @regression
  Scenario: Remove a product from the cart
    Given user has added "Sauce Labs Backpack" to the cart
    And user has added "Sauce Labs Onesie" to the cart
    When user opens the cart
    And user removes "Sauce Labs Backpack" from the cart
    Then the cart badge should show 1
    And the cart should contain the added products

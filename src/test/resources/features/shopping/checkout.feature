@checkout
Feature: Checkout
  As a shopper
  I want to pay for the products in my cart
  So that my order is placed

  Background:
    Given user is logged in as "STANDARD"
    And user has added "Sauce Labs Backpack" to the cart

  @smoke @regression
  Scenario: Complete a purchase
    When user checks out with the following information:
      | firstName | lastName | postalCode |
      | Jane      | Doe      | 10000      |
    And user completes the order
    Then user should see the order confirmation "Thank you for your order!"

  @regression @negative
  Scenario Outline: Checkout requires <missing>
    When user checks out with the following information:
      | firstName   | lastName   | postalCode   |
      | <firstName> | <lastName> | <postalCode> |
    Then user should see the checkout error "<error>"

    Examples:
      | missing     | firstName | lastName | postalCode | error                          |
      | first name  |           | Doe      | 10000      | Error: First Name is required  |
      | last name   | Jane      |          | 10000      | Error: Last Name is required   |
      | postal code | Jane      | Doe      |            | Error: Postal Code is required |

@inventory
Feature: Product catalogue
  As a shopper
  I want to browse and sort the catalogue
  So that I can find products quickly

  Background:
    Given user is logged in as "STANDARD"

  @smoke @regression
  Scenario: Catalogue lists all products
    Then the catalogue should list 6 products

  @regression
  Scenario Outline: Sort products by <sort>
    When user sorts products by "<sort>"
    Then products should be sorted by "<sort>"

    Examples:
      | sort                |
      | Name (A to Z)       |
      | Name (Z to A)       |
      | Price (low to high) |
      | Price (high to low) |

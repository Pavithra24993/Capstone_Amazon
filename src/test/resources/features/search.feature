Feature: Validate Search Product Feature

Scenario: Search for a product using valid keyword
    Given Open Amazon website
    When Search for valid product "mobile"
    Then Verify search results are displayed

Scenario: Search for a product using invalid keyword
    Given Open Amazon website
    When Search for invalid product "invalidproduct123"
    Then Verify no results are displayed for invalid product

Scenario: Search for a product using special characters
    Given Open Amazon website
    When Search for product with symbols "@@@###"
    Then Verify no results are displayed for special characters

Scenario: Verify search results page is displayed
    Given Open Amazon website
    When Search for product "laptop" to display
    Then search page is verfied

Scenario: Verify products are listed based on search keyword
    Given Open Amazon website
    When Search for product "Samsung" to verify
    Then Verify products are displayed

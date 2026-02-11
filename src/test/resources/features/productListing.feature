Feature: Product Listing Verification
 
  Scenario: Check multiple products are shown on listing page
    Given the user is on the Amazon homepage
    And the user searches for a product "laptop"
    Then the product listing page should display several items

  Scenario: Filter products by price and validate results
    Given the user is on the Amazon homepage
    And the user searches for a product "laptop"
    When the user sets a price filter "50000-100000"
    Then the displayed products should match the selected price range

  Scenario: Filter products by brand and validate results
    Given the user is on the Amazon homepage
    And the user searches for a product "laptop"
    When the user selects the brand filter "HP"
    Then only products from the brand "HP" should be shown

  Scenario: Remove applied filters and confirm results reset
    Given the user is on the Amazon homepage
    And the user searches for a product "laptop"
    When the user clears all filters
    Then the product listing page should show the original product list

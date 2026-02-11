Feature: Sorting Module Verification

Scenario: Sort products by price low to high
  Given user launches amazon website
  When user searches product "laptop" for sorting
  And user sorts by "Price: Low to High"
  Then sorted results should be displayed

Scenario: Sort products by average customer review
  Given user launches amazon website
  When user searches product "laptop" for sorting
  And user sorts by "Avg. Customer Review"
  Then sorted results should be displayed

Scenario: Verify sorting refreshes product list
  Given user launches amazon website
  When user searches product "laptop" for sorting
  And user sorts by "Newest Arrivals"
  Then sorted results should be displayed

Feature: Amazon Home Page Verification

  Scenario: Verify Amazon home page loads successfully
    Given user launches the browser
    When user opens Amazon application
    Then home page should load successfully

  Scenario: Verify location selection popup handling
    Given user launches the browser
    When user opens Amazon application
    Then location popup should be handled

  Scenario: Verify presence of search box on home page
    Given user launches the browser
    When user opens Amazon application
    Then search box should be visible

  Scenario: Verify presence of category navigation menu
    Given user launches the browser
    When user opens Amazon application
    Then category menu should be visible

  Scenario: Verify presence of banners and deals section
    Given user launches the browser
    When user opens Amazon application
    Then banners section should be visible
    
   



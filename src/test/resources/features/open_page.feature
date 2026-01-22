Feature: Open home page

  Scenario: Open the home page
    Given the user opens the home page
    Then the page title should contain "Welcome"

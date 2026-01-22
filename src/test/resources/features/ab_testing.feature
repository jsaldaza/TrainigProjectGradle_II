Feature: AB Testing experiment

  Scenario: User views the AB Testing experiment
    Given the user opens the home page
    When the user navigates to the AB Testing page
    Then the experiment title should be displayed

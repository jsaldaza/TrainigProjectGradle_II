Feature: Open a web page

  Scenario: Open a web page
    Given Juan opens the page "https://the-internet.herokuapp.com/"
    Then the page title should be displayed

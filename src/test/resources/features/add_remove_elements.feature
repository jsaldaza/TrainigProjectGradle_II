Feature: Add and Remove Elements

  Scenario: User adds and removes elements
    Given the user opens the home page
    When the user navigates to Add Remove Elements page
    And the user adds an element
    Then one delete button should be displayed

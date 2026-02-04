Feature: OrangeHRM Login
  Scenario: Logo presence on OrangeHRM home page
    Given I launch chrome browser
    When I open Orange HRM home page
    Then I verify that logo present on page
    And close browser
@negativeScenario
Feature: Negative Scenario - Invalid login
  Scenario: Invalid login shows error
    Given I attempt login with invalid credentials
    Then I should see an authentication error message
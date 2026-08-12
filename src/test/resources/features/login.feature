
Feature: Login

  Scenario: Successful login

    Given I am on the login page
    When I enter username "testuser"
    And I enter password "password123"
    And I click on the login button
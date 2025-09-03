@wip
Feature: Login Test -4

  Scenario: Positive Login Test -5
    Given The user is on the login page
    When The user enters valid credentials "liorariven@gmail.com" and "Irem.2113"
    Then The user should be able to see "remyoku" on the dashboard page

  Scenario: Positive Login Test -6
    Given The user is on the login page
    When The user enters valid credentials "rosa@test.com" and "Test123456"
    Then The user should be able to see "Rosa" on the dashboard page

  Scenario: Positive Login Test -7
    Given The user is on the login page
    When The user enters valid credentials "mike@gmail.com" and "mike1234"
    Then The user should be able to see "mike" on the dashboard page
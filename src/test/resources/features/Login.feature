@wip
Feature: Login Test -1

  Scenario: Positive Login Test -1
    Given The user is on the login page
    When The user enters valid credentials "liorariven@gmail.com" and "Irem.2113"
    Then The user should be able to see "remyoku" on the dashboard page

  Scenario: Positive Login Test -2
    Given The user is on the login page
    When The user enters valid credentials "rosa@test.com" and "Test123456"
    Then The user should be able to see "Rosa" on the dashboard page

  Scenario: Positive Login Test -3
    Given The user is on the login page
    When The user enters valid credentials "mike@gmail.com" and "mike1234"
    Then The user should be able to see "mike" on the dashboard page

  Scenario: Positive Login Test -4
    Given The user is on the login page
    When The user enters valid credentials "leeroyjenkins@email.com" and "1234.Asdf"
    Then The user should be able to see "Leeroy" on the dashboard page
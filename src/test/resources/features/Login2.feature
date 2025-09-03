@wip
Feature: Login Tests -3

  Scenario Outline: Positive Login Test with Outline
    Given The user is on the login page
    When The user enters valid credentials "<email>" and "<password>"
    Then The user should be able to see "<username>" on the dashboard page
    Examples:
      | email                | password   | username    |
      | liorariven@gmail.com | Irem.2113  | remyoku     |
      | rosa@test.com        | Test123456 | Rosa        |
      | mgezer@gmail.com     | Mg12345678 | Melih Gezer |
      | user33@test.com      | Test123456 | User33      |
Feature: Login Functionality

  Scenario Outline: Login attempt with various credentials
    Given I am on the login page
    When I login with email "<email>" and password "<password>"
    Then I should see the message "<result>"

    Examples:
      | email                   | password     | result          |
      | andra.ionascu@test.com  | Parola123!   | Hello           |
      | mailgresit@test.com     | Gresit1!     | Email or password was incorrect       |
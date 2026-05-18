Feature: Profile management

  Scenario: Edit profile settings
    Given I am logged in and on the feed page
    When I navigate to settings and update my profile:
      | first_name   | QA Andra |
      | last_name    | Ionascu  |
    Then the profile is updated successfully
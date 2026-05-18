Feature: Feed Functionality

  Scenario: Create a new post on the feed
    Given I am logged in and on the feed page
    When I type "Salutare, acesta este un test automat!" in the post box
    And I click the post button
    Then the new post should be visible on my feed
Feature: Session setup
  Background:
    Given the homepage is open
  @smoke
  Scenario: Default setup
    Then the default setup is available
  @negative
  Scenario: Empty topic guard
    When I clear all topics
    Then starting is disabled
  Scenario: Topic pool caps requested size
    When I clear all topics
    And I select only the first topic
    And I start practice with 100 questions
    Then the session contains 20 questions
    And all questions belong to the selected topic
  Scenario Outline: Practice size
    When I start practice with <size> questions
    Then the session contains <size> questions
    And practice has no timer
    Examples:
      | size |
      | 10 |
      | 20 |
      | 100 |

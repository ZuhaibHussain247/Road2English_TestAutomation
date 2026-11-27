Feature: Exam conditions
  Background:
    Given the homepage is open
  @smoke
  Scenario: Full mock timer
    When I start a full mock exam
    Then the session contains 24 questions
    And the exam timer counts down from 45 minutes
  @candidate
  Scenario: Conventional exam does not reveal answers
    When I start a full mock exam
    Then mock exam answers cannot be checked before submission

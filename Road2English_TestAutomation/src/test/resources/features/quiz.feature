Feature: Answering and navigation
  Background:
    Given the homepage is open
    When I start practice with 100 questions
  @negative
  Scenario: Unanswered submission
    When I submit the session
    Then submission is blocked at an unanswered question
  Scenario: Multiple answer limit
    When I find a question requiring 2 answers
    And I choose the first answer
    Then checking is disabled
    When I choose the second answer
    Then the selection limit is enforced
  Scenario Outline: Answer feedback
    When I find a question requiring <count> answers
    And I answer <choice> and check
    Then feedback is "<feedback>" and answers are locked
    Examples:
      | count | choice | feedback |
      | 1 | correctly | correct |
      | 2 | correctly | correct |
      | 1 | incorrectly | incorrect |
      | 2 | incorrectly | incorrect |
  Scenario: Navigation retains choices
    When I answer the first question and navigate away and back
    Then the first answer is retained
  Scenario: Exit session
    When I exit the session
    Then the homepage is displayed

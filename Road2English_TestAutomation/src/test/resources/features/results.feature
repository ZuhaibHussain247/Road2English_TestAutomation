Feature: Results and review
  Background:
    Given the homepage is open
  @smoke
  Scenario: Mixed practice score
    When I start practice with 10 questions
    And I complete the session with 6 correct answers
    Then results show 6 out of 10 and "PRACTICE"
    And I can review the last question and restart
  Scenario Outline: Mock exam pass boundary
    When I start a full mock exam
    And I complete the session with <score> correct answers
    Then results show <score> out of 24 and "<status>"
    Examples:
      | score | status |
      | 18 | PASS |
      | 17 | KEEP PRACTISING |

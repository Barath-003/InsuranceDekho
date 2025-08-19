Feature: Advisor navigation and functionality check
  Scenario: Test5 execution
    Given the user is homepage for Test5
    When the user navigates to Insurance Advisors in Mumbai for Test5
    When selects Health Insurance expertise for Test5
    When selects Star Health insurance company for Test5
    When selects ratings more than 4.5 stars for Test5
    Then the ratings filter should be applied in Test5

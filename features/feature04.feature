Feature: Advisor navigation and functionality check
  Scenario: Test4 execution
    Given InsuranceDekho homepage for Test4
    When the user navigates to Insurance Advisors in Mumbai for Test4
    When selects Health Insurance expertise for Test4
    When selects Star Health insurance company for Test4
    Then the company filter should be applied in Test4

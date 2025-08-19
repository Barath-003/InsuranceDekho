Feature: Checking the filter 
  Scenario: Test7 execution
    Given the user is in InsuranceDekho homepage for Test7
    When the user navigates to Insurance Advisors in Mumbai for Test7
    When selects Health Insurance expertise for Test7
    When selects Star Health insurance company for Test7
    When selects ratings more than 4.5 stars for Test7
    When selects experience more than 10 years for Test7
    Then the experience filter should be applied in Test7


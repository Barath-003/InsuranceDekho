Feature: Apply Experience Filter Delhi
  Scenario: Test8 execution
    Given a InsuranceDekho homepage for Test8
    When the user navigates to Insurance Advisors in New Delhi for Test8
    When selects Health Insurance expertise for Test8
    When selects Star Health insurance company for Test8
    When selects ratings more than 4.5 stars for Test8
    When selects experience more than 10 years for Test8
    Then the experience filter should be applied in Test8

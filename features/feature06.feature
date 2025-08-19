Feature: Functionality check for the advisor page
  Scenario: Test6 execution
    Given the user is on the Insurance page for Test6
    When the user navigates to Insurance Advisors in Mumbai for Test6
    When selects Health Insurance expertise for Test6
    When selects Star Health insurance company for Test6
    When selects ratings more than 4.5 stars for Test6
    Then the ratings filter should be applied in Test6

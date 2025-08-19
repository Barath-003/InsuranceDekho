Feature: Fill and Submit Booking Form
  Scenario: Test10 execution
    Given the user is on a InsuranceDekho homepage for Test10
    When the user navigates to Insurance Advisors in New Delhi for Test10
    When clicks on the Book button for Test10
    When selects Male gender for Test10
    When enters Name and Mobile Number for Test10
    When checks the agreement checkbox for Test10
    When clicks on Submit button for Test10
    Then the form should be submitted and popup closed in Test10

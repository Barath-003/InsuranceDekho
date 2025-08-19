package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdvisorPageAction;
import pages.DelhiAdvisorPage;
import pages.HealthInsurancePage;
import pages.LicensePage;
import pages.MumbaiAdvisorPage;
import utils.Base;

public class StepDefinition14 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test14");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user is on the homepage for Test14")
    public void the_user_is_on_the_homepage_for_Test14() {
    }
    @When("the user navigates to Insurance Advisors in New Delhi for Test14")
    public void the_user_navigates_to_Insurance_Advisors_in_New_Delhi_for_Test14() {
        advisorPage.insuranceAdvisorNav();
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @When("clicks on the Advisor Name for Test14")
    public void clicks_on_the_Advisor_Name_for_Test14() {
        healthInsurancePage.advisorName();
    }
    @Then("the advisor profile should be displayed in Test14")
    public void the_advisor_profile_should_be_displayed_in_Test14() {
    }
}


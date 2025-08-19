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

public class StepDefinition01 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test1");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user on the InsuranceDekho homepage for Test1")
    public void the_user_on_the_InsuranceDekho_homepage_for_Test1() {
    }
    @When("the user hovers over the Insurance Advisor navigation in Test1")
    public void the_user_hovers_over_the_Insurance_Advisor_navigation_in_Test1() {
        advisorPage.insuranceAdvisorNav();
    }
    @When("clicks on Insurance Advisors in New Delhi for Test1")
    public void clicks_on_Insurance_Advisors_in_New_Delhi_for_Test1() {
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @Then("the Delhi Advisor page should be displayed in Test1")
    public void the_Delhi_Advisor_page_should_be_displayed_in_Test1() {
    }
}
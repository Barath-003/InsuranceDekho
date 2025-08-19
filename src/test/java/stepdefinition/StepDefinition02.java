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

public class StepDefinition02 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test2");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user on the InsuranceDekho homepage for Test2")
    public void the_user_on_the_InsuranceDekho_homepage_for_Test2() {
    }
    @When("the user hovers over the Insurance Advisor navigation in Test2")
    public void the_user_hovers_over_the_Insurance_Advisor_navigation_in_Test2() {
        advisorPage.insuranceAdvisorNav();
    }
    @When("clicks on Insurance Advisors in Mumbai for Test2")
    public void clicks_on_Insurance_Advisors_in_Mumbai_for_Test2() {
        mumbaiAdvisorPage.insuranceAdvisorMumbai();
    }
    @Then("the Mumbai Advisor page should be displayed in Test2")
    public void the_Mumbai_Advisor_page_should_be_displayed_in_Test2() {
    }
}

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

public class StepDefinition03 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test3");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user is on the Dekho homepage for Test3")
    public void the_user_is_on_the_Dekho_homepage_for_Test3() {
    }
    @When("the user hovers over the Insurance Advisor navigation in Test3")
    public void the_user_hovers_over_the_Insurance_Advisor_navigation_in_Test3() {
        advisorPage.insuranceAdvisorNav();
    }
    @When("clicks on Insurance Advisors in Mumbai for Test3")
    public void clicks_on_Insurance_Advisors_in_Mumbai_for_Test3() {
        mumbaiAdvisorPage.insuranceAdvisorMumbai();
    }
    @When("selects Health Insurance expertise for Test3")
    public void selects_Health_Insurance_expertise_for_Test3() {
        healthInsurancePage.insuranceExpertise();
    }
    @Then("the Health Insurance section should be displayed in Test3")
    public void the_Health_Insurance_section_should_be_displayed_in_Test3() {
    }
}

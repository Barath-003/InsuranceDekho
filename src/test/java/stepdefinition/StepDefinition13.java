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

public class StepDefinition13 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test13");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user is on the InsuranceDekho page for Test13")
    public void the_user_is_on_the_InsuranceDekho_page_for_Test13() {
    }
    @When("the user navigates to Insurance Advisors in New Delhi for Test13")
    public void the_user_navigates_to_Insurance_Advisors_in_New_Delhi_for_Test13() {
        advisorPage.insuranceAdvisorNav();
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @When("clicks on the Instagram footer link for Test13")
    public void clicks_on_the_Instagram_footer_link_for_Test13() {
        healthInsurancePage.instaFooter();
    }
    @Then("the Instagram page should open in Test13")
    public void the_Instagram_page_should_open_in_Test13() {
    }
}


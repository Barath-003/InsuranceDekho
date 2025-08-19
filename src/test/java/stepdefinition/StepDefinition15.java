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

public class StepDefinition15 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test15");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("user is on the InsuranceDekho homepage for Test15")
    public void user_is_on_the_InsuranceDekho_homepage_for_Test15() {
    }
    @When("the user navigates to Insurance Advisors in New Delhi for Test15")
    public void the_user_navigates_to_Insurance_Advisors_in_New_Delhi_for_Test15() {
        advisorPage.insuranceAdvisorNav();
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @When("clicks on the IRDA License link for Test15")
    public void clicks_on_the_IRDA_License_link_for_Test15() {
        licensePage.License();
    }
    @Then("the license information should be displayed in Test15")
    public void the_license_information_should_be_displayed_in_Test15() {
    }
}

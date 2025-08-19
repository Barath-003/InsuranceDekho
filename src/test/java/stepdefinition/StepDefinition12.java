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

public class StepDefinition12 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test12");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user is on the InsuranceDekho home for Test12")
    public void the_user_is_on_the_InsuranceDekho_home_for_Test12() {
    }
    @When("the user navigates to Insurance Advisors in New Delhi for Test12")
    public void the_user_navigates_to_Insurance_Advisors_in_New_Delhi_for_Test12() {
        advisorPage.insuranceAdvisorNav();
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @When("clicks on the Phone footer link for Test12")
    public void clicks_on_the_Phone_footer_link_for_Test12() {
        healthInsurancePage.phoneFooter();
    }
    @Then("the phone dialer should open in Test12")
    public void the_phone_dialer_should_open_in_Test12() {
    }
}

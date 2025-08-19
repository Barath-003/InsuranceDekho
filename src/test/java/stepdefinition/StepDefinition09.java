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

public class StepDefinition09 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test9");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("on InsuranceDekho homepage for Test9")
    public void on_InsuranceDekho_homepage_for_Test9() {
    }
    @When("the user navigates to Insurance Advisors in New Delhi for Test9")
    public void the_user_navigates_to_Insurance_Advisors_in_New_Delhi_for_Test9() {
        advisorPage.insuranceAdvisorNav();
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @When("clicks on the Book button for Test9")
    public void clicks_on_the_Book_button_for_Test9() {
        healthInsurancePage.bookButton();
    }
    @Then("the booking form should be displayed in Test9")
    public void the_booking_form_should_be_displayed_in_Test9() {
    }
}
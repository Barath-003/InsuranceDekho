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

public class StepDefinition10 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test10");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user is on a InsuranceDekho homepage for Test10")
    public void the_user_is_on_a_InsuranceDekho_homepage_for_Test10() {
    }
    @When("the user navigates to Insurance Advisors in New Delhi for Test10")
    public void the_user_navigates_to_Insurance_Advisors_in_New_Delhi_for_Test10() {
        advisorPage.insuranceAdvisorNav();
        delhiAdvisorPage.insuranceAdvisorDelhi();
    }
    @When("clicks on the Book button for Test10")
    public void clicks_on_the_Book_button_for_Test10() {
        healthInsurancePage.bookButton();
    }
    @When("selects Male gender for Test10")
    public void selects_Male_gender_for_Test10() {
        healthInsurancePage.male();
    }
    @When("enters Name and Mobile Number for Test10")
    public void enters_Name_and_Mobile_Number_for_Test10() {
        healthInsurancePage.name();
        healthInsurancePage.mobileNumber();
    }
    @When("checks the agreement checkbox for Test10")
    public void checks_the_agreement_checkbox_for_Test10() {
        healthInsurancePage.checkBox();
    }
    @When("clicks on Submit button for Test10")
    public void clicks_on_Submit_button_for_Test10() {
        healthInsurancePage.submitButton();
    }
    @Then("the form should be submitted and popup closed in Test10")
    public void the_form_should_be_submitted_and_popup_closed_in_Test10() {
        healthInsurancePage.closeUp();
    }
}

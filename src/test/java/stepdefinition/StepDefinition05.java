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

public class StepDefinition05 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test5");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("the user is homepage for Test5")
    public void the_user_is_homepage_for_Test5() {
    }
    @When("the user navigates to Insurance Advisors in Mumbai for Test5")
    public void the_user_navigates_to_Insurance_Advisors_in_Mumbai_for_Test5() {
        advisorPage.insuranceAdvisorNav();
        mumbaiAdvisorPage.insuranceAdvisorMumbai();
    }
    @When("selects Health Insurance expertise for Test5")
    public void selects_Health_Insurance_expertise_for_Test5() {
        healthInsurancePage.insuranceExpertise();
    }
    @When("selects Star Health insurance company for Test5")
    public void selects_Star_Health_insurance_company_for_Test5() {
        healthInsurancePage.insuranceCompany();
    }
    @When("selects ratings more than 4.5 stars for Test5")
    public void selects_ratings_more_than_45_stars_for_Test5() {
        healthInsurancePage.ratings();
    }
    @Then("the ratings filter should be applied in Test5")
    public void the_ratings_filter_should_be_applied_in_Test5() {
    }
}

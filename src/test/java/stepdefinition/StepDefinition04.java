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

public class StepDefinition04 extends Base {
    public static ExtentTest test = Hooks.report.createTest("Test4");
    public AdvisorPageAction advisorPage = new AdvisorPageAction(driver, test);
    public DelhiAdvisorPage delhiAdvisorPage = new DelhiAdvisorPage(driver, test);
    public MumbaiAdvisorPage mumbaiAdvisorPage = new MumbaiAdvisorPage(driver, test);
    public HealthInsurancePage healthInsurancePage = new HealthInsurancePage(driver, test);
    public LicensePage licensePage = new LicensePage(driver, test);

    @Given("InsuranceDekho homepage for Test4")
    public void InsuranceDekho_homepage_for_Test4() {
    }
    @When("the user navigates to Insurance Advisors in Mumbai for Test4")
    public void the_user_navigates_to_Insurance_Advisors_in_Mumbai_for_Test4() {
        advisorPage.insuranceAdvisorNav();
        mumbaiAdvisorPage.insuranceAdvisorMumbai();
    }
    @When("selects Health Insurance expertise for Test4")
    public void selects_Health_Insurance_expertise_for_Test4() {
        healthInsurancePage.insuranceExpertise();
    }
    @When("selects Star Health insurance company for Test4")
    public void selects_Star_Health_insurance_company_for_Test4() {
        healthInsurancePage.insuranceCompany();
    }
    @Then("the company filter should be applied in Test4")
    public void the_company_filter_should_be_applied_in_Test4() {
    }
}


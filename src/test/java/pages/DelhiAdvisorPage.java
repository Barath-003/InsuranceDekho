
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.DelhiAdvisorLocators;
import utils.LoggerHandler;
import utils.WebDriverHelpher;

public class DelhiAdvisorPage {

    public static WebDriver driver;
    public ExtentTest test;
    public WebDriverHelpher helper;

    public DelhiAdvisorPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelpher(driver);
    }

    /**
     * Method Name: insuranceAdvisorDelhi
     * Author: Barath
     * Description: Clicks on the Delhi Advisor element after waiting for its visibility.
     * Return Type: void
     * Parameters: none
     */
    public void insuranceAdvisorDelhi() {
        try {
            helper.waitForElementToBeVisible(DelhiAdvisorLocators.delhiBy, 10);
            helper.clickOnElement(DelhiAdvisorLocators.delhiBy);
            Thread.sleep(2000);
            LoggerHandler.info("Clicked on Delhi Advisor.");
            test.log(Status.PASS, "Clicked on Delhi Advisor.");
        } catch (Exception e) {
            LoggerHandler.info("Failed to click on Delhi Advisor");
            test.log(Status.FAIL, "Failed to click on Delhi Advisor");
        }
    }
}

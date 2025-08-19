
package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.MumbaiAdvisorLocators;
import utils.LoggerHandler;
import utils.WebDriverHelpher;

public class MumbaiAdvisorPage {

    public static WebDriver driver;
    public ExtentTest test;
    public WebDriverHelpher helper;

    public MumbaiAdvisorPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelpher(driver);
    }

    /**
     * Method Name: insuranceAdvisorMumbai
     * Author: Barath
     * Description: Scrolls to and clicks on the Mumbai Advisor element.
     * Return Type: void
     * Parameters: none
     */
    public void insuranceAdvisorMumbai() {
        try {
            helper.waitForElementToBeVisible(MumbaiAdvisorLocators.mumbaiBy, 10);
            helper.scrolllit();
            helper.clickOnElement(MumbaiAdvisorLocators.mumbaiBy);
            Thread.sleep(2000);
            LoggerHandler.info("Clicked on Mumbai Advisor.");
            test.log(Status.PASS, "Clicked on Mumbai Advisor.");
        } catch (Exception e) {
            LoggerHandler.info("Failed to click on Mumbai Advisor");
            test.log(Status.FAIL, "Failed to click on Mumbai Advisor");
        }
    }
}

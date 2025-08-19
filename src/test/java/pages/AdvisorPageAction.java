package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.AdvisorLocators;
import utils.LoggerHandler;
import utils.WebDriverHelpher;

public class AdvisorPageAction {
    public static WebDriver driver;
    public ExtentTest test;
    public WebDriverHelpher helper;

    public AdvisorPageAction(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelpher(driver);
    }

    /**
     * Method Name: insuranceAdvisorNav
     * Author: Barath
     * Description: Navigates to the Insurance Advisor section by hovering over the navigation element.
     * Return Type: void
     * Parameters: none
     */
    public void insuranceAdvisorNav() {
        try {
            helper.waitForElementToBeVisible(AdvisorLocators.advisornav, 10);
            helper.hoverElement(AdvisorLocators.advisornav);
            LoggerHandler.info("Hovered over Insurance Advisor navigation.");
            test.log(Status.PASS, "Hovered over Insurance Advisor navigation.");
        } catch (Exception e) {
            LoggerHandler.info("Failed to hover over Insurance Advisor navigation");
            test.log(Status.FAIL, "Failed to hover over Insurance Advisor navigation");
        }
    }
}

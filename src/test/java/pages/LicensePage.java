package pages;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.LicenseLocators;
import utils.LoggerHandler;
import utils.Screenshot;
import utils.WebDriverHelpher;

public class LicensePage {

    public static WebDriver driver;
    public ExtentTest test;
    public WebDriverHelpher helper;

    public LicensePage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        helper = new WebDriverHelpher(driver);
    }

    /**
     * Method Name: License
     * Author: Barath
     * Description: Clicks on the License element and captures a screenshot.
     * Return Type: void
     * Parameters: none
     */
    public void License() {
        try {
            helper.clickOnElement(LicenseLocators.licenseBy);
            LoggerHandler.info("Successfully clicked on License.");
            test.log(Status.PASS, "Successfully clicked on License.");
            Screenshot.takeScreenshot(driver, "License");
            Thread.sleep(2000);
        } catch (Exception e) {
            LoggerHandler.error("Failed to click on License. Exception: " + e.getMessage());
            test.log(Status.FAIL, "Failed to click on License. Exception: " + e.getMessage());
        }
    }
}

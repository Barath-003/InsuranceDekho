package pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HealthInsuranceLocators;
import utils.ExcelReader;
import utils.LoggerHandler;
import utils.Reporter;
import utils.Screenshot;
import utils.WebDriverHelpher;

public class HealthInsurancePage {

	public static WebDriver driver;
	public ExtentTest test;
	public WebDriverHelpher helper;

	public HealthInsurancePage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		this.test = test;
		helper = new WebDriverHelpher(driver);
	}

	/**
	 * Method Name: insuranceExpertise 
	 * Author: Barath 
	 * Description: Clicks on the Health Insurance expertise section. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void insuranceExpertise() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.HealthInsurance, 10);
			helper.clickOnElement(HealthInsuranceLocators.HealthInsurance);
			LoggerHandler.info("Clicked on Health Insurance expertise.");
			test.log(Status.PASS, "Clicked on Health Insurance expertise.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Health Insurance expertise");
			test.log(Status.FAIL, "Failed to click on Health Insurance expertise");
		}
	}

	/**
	 * Method Name: insuranceCompany 
	 * Author: Barath 
	 * Description: Clicks on the Insurance Company element. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void insuranceCompany() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.starBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.starBy);
			LoggerHandler.info("Clicked on Insurance Company.");
			test.log(Status.PASS, "Clicked on Insurance Company.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Insurance Company");
			test.log(Status.FAIL, "Failed to click on Insurance Company");
		}
	}

	/**
	 * Method Name: ratings 
	 * Author: Barath 
	 * Description: Clicks on the Ratings
	 *Return Type: void 
	 * Parameters: none
	 */
	public void ratings() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.ratingBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.ratingBy);
			LoggerHandler.info("Clicked on Ratings.");
			test.log(Status.PASS, "Clicked on Ratings.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Ratings");
			test.log(Status.FAIL, "Failed to click on Ratings");
		}
	}

	/**
	 * Method Name: experience 
	 * Author: Barath 
	 * Description: Clicks on the Experienceelement. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void experience() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.experienceBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.experienceBy);
			LoggerHandler.info("Clicked on Experience.");
			test.log(Status.PASS, "Clicked on Experience.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Experience");
			test.log(Status.FAIL, "Failed to click on Experience");
		}
	}

	/**
	 * Method Name: bookButton 
	 * Author: Barath 
	 * Description: Clicks on the Bookbutton. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void bookButton() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.bookBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.bookBy);
			LoggerHandler.info("Clicked on Book button.");
			test.log(Status.PASS, "Clicked on Book button.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Book button");
			test.log(Status.FAIL, "Failed to click on Book button");
		}
	}

	/**
	 * Method Name: male Author: Barath 
	 * Description: Selects the Male gender option.
	 * Return Type: void 
	 * Parameters: none
	 */
	public void male() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.maleBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.maleBy);
			LoggerHandler.info("Selected Male gender.");
			test.log(Status.PASS, "Selected Male gender.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to select Male gender");
			test.log(Status.FAIL, "Failed to select Male gender");
		}
	}

	/**
	 * Method Name: name 
	 * Author: Barath 
	 * Description: Enters the user's name from Excel data into the name field. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void name() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.nameBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.nameBy);
			helper.sendValues(HealthInsuranceLocators.nameBy,
					ExcelReader.readData(System.getProperty("user.dir") + "/testdata/data.xlsx", "Sheet1", 0, 0));
			LoggerHandler.info("Entered Name.");
			test.log(Status.PASS, "Entered Name.");
		} catch (IOException e) {
			LoggerHandler.info("Failed to enter Name");
			test.log(Status.FAIL, "Failed to enter Name");
		}
	}

	/**
	 * Method Name: mobileNumber 
	 * Author: Barath 
	 * Description: Enters the user's mobile number from Excel data into the mobile field. 
	 * Return Type: void
	 * Parameters: none
	 */
	public void mobileNumber() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.mobileBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.mobileBy);
			helper.sendValues(HealthInsuranceLocators.mobileBy,
					ExcelReader.readData(System.getProperty("user.dir") + "/testdata/data.xlsx", "Sheet1", 0, 1));
			LoggerHandler.info("Entered Mobile Number.");
			test.log(Status.PASS, "Entered Mobile Number.");
		} catch (IOException e) {
			LoggerHandler.info("Failed to enter Mobile Number");
			test.log(Status.FAIL, "Failed to enter Mobile Number");
		}
	}

	/**
	 * Method Name: checkBox 
	 * Author: Barath Description: Clicks on the checkbox element. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void checkBox() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.checkBox, 10);
			helper.clickOnElement(HealthInsuranceLocators.checkBox);
			LoggerHandler.info("Clicked on Checkbox.");
			test.log(Status.PASS, "Clicked on Checkbox.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Checkbox");
			test.log(Status.FAIL, "Failed to click on Checkbox");
		}
	}

	/**
	 * Method Name: submitButton 
	 * Author: Barath 
	 * Description: Clicks the submit button multiple times and captures a screenshot. 
	 * Return Type: void
	 * Parameters: none
	 */
	public void submitButton() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.submitBy, 10);
			for (int i = 0; i < 9; i++) {
				helper.clickOnElement(HealthInsuranceLocators.submitBy);
			}
			LoggerHandler.info("Clicked on Submit button.");
			test.log(Status.PASS, "Clicked on Submit button.");
			Screenshot.takeScreenshot(driver, "Submit clicked");
			Reporter.attachScreenShot(driver, test, "Submit", "Submit clicked");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Submit button");
			test.log(Status.FAIL, "Failed to click on Submit button");
		}
	}

	/**
	 * Method Name: closeUp 
	 * Author: Barath 
	 * Description: Closes the popup and captures a screenshot. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void closeUp() {
		try {
			Thread.sleep(3000);
			helper.waitForElementToBeVisible(HealthInsuranceLocators.closeBy, 20);
			helper.clickOnElement(HealthInsuranceLocators.closeBy);
			LoggerHandler.info("Closed the popup.");
			test.log(Status.PASS, "Closed the popup.");
			Screenshot.takeScreenshot(driver, "Pop Up verified");
			Reporter.attachScreenShot(driver, test, "Pop Up", "Verified");
			Thread.sleep(3000);
		} catch (Exception e) {
			LoggerHandler.info("Failed to close the popup");
			test.log(Status.FAIL, "Failed to close the popup");
		}
	}

	/**
	 * Method Name: emailFooter 
	 * Author: Barath 
	 * Description: Clicks on the email link in the footer. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void emailFooter() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.emailBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.emailBy);
			LoggerHandler.info("Clicked on Email footer.");
			test.log(Status.PASS, "Clicked on Email footer.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Email footer");
			test.log(Status.FAIL, "Failed to click on Email footer");
		}
	}

	/**
	 * Method Name: phoneFooter 
	 * Author: Barath 
	 * Description: Clicks on the phone link in the footer. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void phoneFooter() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.footerphoneBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.footerphoneBy);
			LoggerHandler.info("Clicked on Phone footer.");
			test.log(Status.PASS, "Clicked on Phone footer.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Phone footer");
			test.log(Status.FAIL, "Failed to click on Phone footer");
		}
	}

	/**
	 * Method Name: instaFooter 
	 * Author: Barath 
	 * Description: Clicks on the Instagram link in the footer. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void instaFooter() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.instaBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.instaBy);
			LoggerHandler.info("Clicked on Instagram footer.");
			test.log(Status.PASS, "Clicked on Instagram footer.");
		} catch (Exception e) {
			LoggerHandler.info("Failed to click on Instagram footer");
			test.log(Status.FAIL, "Failed to click on Instagram footer");
		}
	}

	/**
	 * Method Name: advisorName 
	 * Author: Barath 
	 * Description: Clicks on the advisor's name element. 
	 * Return Type: void 
	 * Parameters: none
	 */
	public void advisorName() {
		try {
			helper.waitForElementToBeVisible(HealthInsuranceLocators.advisorNameBy, 10);
			helper.clickOnElement(HealthInsuranceLocators.advisorNameBy);
			LoggerHandler.info("Successfully clicked on Advisor Name.");
			test.log(Status.PASS, "Successfully clicked on Advisor Name.");
		} catch (Exception e) {
			LoggerHandler.error("Failed to click on Advisor Name. Exception: " + e.getMessage());
			test.log(Status.FAIL, "Failed to click on Advisor Name. Exception: " + e.getMessage());
		}
	}

}

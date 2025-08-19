
package stepdefinition;
import com.aventstack.extentreports.ExtentReports;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import utils.Base;
import utils.Reporter;

public class Hooks extends Base {

    public static ExtentReports report;

    /**
     * Method Name: getReport
     * Author: Barath
     * Description: Initializes the ExtentReports instance before all tests.
     * Return Type: void
     * Parameters: none
     */
    @BeforeAll
    public static void getReport() {
        report = Reporter.generateExtentReport("insurance_dekho_bdd");
    }

    /**
     * Method Name: setUp
     * Author: Barath
     * Description: Opens the browser before each test scenario.
     * Return Type: void
     * Parameters: none
     */
    @Before
    public void setUp() {
        openBrowser();
    }

    /**
     * Method Name: tearDown
     * Author: Barath
     * Description: Quits the browser after each test scenario.
     * Return Type: void
     * Parameters: none
     */
    @After
    public void tearDown() {
        driver.quit();
    }

    /**
     * Method Name: flush
     * Author: Barath
     * Description: Flushes the ExtentReports after all test scenarios are executed.
     * Return Type: void
     * Parameters: none
     */
    @AfterAll
    public static void flush() {
        report.flush();
    }
}

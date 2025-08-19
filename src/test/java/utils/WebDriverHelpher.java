package utils;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverHelpher {
	public static WebDriver driver;

		public WebDriverHelpher(WebDriver driver){
			WebDriverHelpher.driver=driver;
		}

		  public void waitForElementToBeVisible(By locator, int timeoutInSeconds) {
		       new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds)).until(ExpectedConditions.visibilityOfElementLocated(locator));

		  }

		public void clickOnElement(By locator) {
			WebElement element=driver.findElement(locator);
			element.click();
		}

		public void sendValues(By locator,String data) {
			WebElement element=driver.findElement(locator);
			element.sendKeys(data);
		}

		public void enterAction(By locator) {
			WebElement element=driver.findElement(locator);
			element.sendKeys(Keys.ENTER);
		}

		public void hoverElement(By locator) {
			WebElement element=driver.findElement(locator);
			Actions actions=new Actions(driver);
				actions.moveToElement(element).perform();
		}


		public String parent;
		public void swicthWindow(By locator) {
			parent=driver.getWindowHandle();
			clickOnElement(locator);
			Set<String> all=driver.getWindowHandles();
			for(String child:all) {
				if(!parent.equals(child)) {
					driver.switchTo().window(child);
				}
			}

		}

		public void scroll1() {
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,7000);");
		}

		public void scrollIntoView(By locator) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(locator);

			// Scroll the element into view (centered)
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
		}



		public void scrolllit() {
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,150);");
		}


		public List<WebElement> getAll(String locator){
			return driver.findElements(By.xpath(locator));
		}


		public void iterate(String locator) {
			List<WebElement> list=getAll(locator);
			for(WebElement ele:list) {
				if(ele.getText().contains("Verizon")) {
					ele.click();
					break;
				}
			}
		}
}

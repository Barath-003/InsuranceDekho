package utils;
 
 
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class Base {
    public static WebDriver driver;
 
    public static void openBrowser() {
        try {
            Properties properties=new Properties();
            FileInputStream fileInputStream=new FileInputStream(System.getProperty("user.dir")+"/config/browser.properties");
            properties.load(fileInputStream);
            driver = new ChromeDriver();
            
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.get(properties.getProperty("url"));
        } catch (FileNotFoundException e) {
            
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
 
 
}
 
 
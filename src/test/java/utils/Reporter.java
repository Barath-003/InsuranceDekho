package utils;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reporter extends Base{
    private static ExtentReports extentReport;

    public static ExtentReports generateExtentReport(String data){
        if(extentReport==null){
            extentReport=new ExtentReports();
            String path=System.getProperty("user.dir")+"/reports/TestReport.html";
            ExtentSparkReporter spark=new ExtentSparkReporter(path);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setReportName("Test Report");
            spark.config().setDocumentTitle("Automation Report");
            extentReport.attachReporter(spark);
        }
        return extentReport;
    }

    public static String captureScreenShot(WebDriver driver,String fileName){
        TakesScreenshot ss=(TakesScreenshot)driver;
        byte[]screenshotBytes=ss.getScreenshotAs(OutputType.BYTES);
        String path=System.getProperty("user.dir")+"/reports/"+fileName+".png";
        FileOutputStream fos;
        try{
            fos=new FileOutputStream(path);
            fos.write(screenshotBytes);
        }catch(FileNotFoundException e){
            e.printStackTrace();
            //
        }
        catch(IOException e){
            e.printStackTrace();
            //
        }
        return "./"+fileName+".png";
    }



    public static void attachScreenShot(WebDriver driver,ExtentTest test,String fileName,String desc){
        String path=captureScreenShot(driver, fileName);
        try
        {
            test.log(Status.INFO,desc,MediaEntityBuilder.createScreenCaptureFromPath(path).build());
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
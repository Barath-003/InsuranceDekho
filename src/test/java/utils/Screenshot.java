package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {

        public static void takeScreenshot(WebDriver driver,String filename){
        String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String screenshotName = filename+"_"+timestamp+".png";
        TakesScreenshot ts = (TakesScreenshot)driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File target = new File(System.getProperty("user.dir")+"/screenshots/");
        File targetFile = new File(target, screenshotName);
        if(!target.exists()){
            target.mkdirs();
        }
        try {
            FileUtils.copyFile(src, targetFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

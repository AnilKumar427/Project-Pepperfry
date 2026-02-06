package base;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class BaseTest {

	//Capture screenshot for the current thread's driver.
    public static String captureScreen(String testName) throws IOException {
        WebDriver driver = (WebDriver) DriverSetup.getTlDriver().get();
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String destPath = System.getProperty("user.dir") + "\\screenshots\\" + testName + ".png";
            File destFile = new File(destPath);
            Files.copy(srcFile, destFile);
            return destFile.getAbsolutePath();
        } catch (org.openqa.selenium.NoSuchWindowException e) {
            System.out.println("Window already closed, screenshot skipped for: " + testName);
            return null;
        }
    }

}

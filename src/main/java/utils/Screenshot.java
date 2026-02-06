package utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Screenshot {
	
	WebDriver driver;
	
	public Screenshot(WebDriver driver) {
		this.driver = driver;
	}

	
	public void takeScreenshot(String prefix) {
		try {
		    File screenshots = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
		    String timestamp = LocalDateTime.now().format(formatter);
	
		    String filePath = "screenshots/" + prefix + "_" + timestamp + ".png";
	
		    Files.createDirectories(Path.of("screenshots"));
		    Files.copy(screenshots.toPath(), Path.of(filePath));
	
		    System.out.println("Screenshot saved at: " + filePath);
			}
		catch(Exception e) {
			System.out.println("failed to capture screenshot");
		}
	}
}




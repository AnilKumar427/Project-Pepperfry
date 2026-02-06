package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverSetup {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static ThreadLocal<WebDriver> getTlDriver() {
		return tlDriver;
	}


	public static WebDriver getDriver(String browser) {

        if (tlDriver.get() == null) {

            if (browser.equalsIgnoreCase("chrome")) {
                tlDriver.set(new ChromeDriver());

            } else if (browser.equalsIgnoreCase("edge")) {
                EdgeOptions options = new EdgeOptions();
                tlDriver.set(new EdgeDriver(options));

            } else {
                tlDriver.set(new ChromeDriver());
            }

            tlDriver.get().manage().window().maximize();
            tlDriver.get().get(ConfigReader.getProperty("url"));
        }

        return tlDriver.get();
    }

    public static void closeDriver(WebDriver driver) {
        if (driver != null) {
            driver.quit();
            tlDriver.remove();
        }
    }
}
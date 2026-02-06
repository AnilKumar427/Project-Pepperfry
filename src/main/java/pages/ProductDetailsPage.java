package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.ConfigReader;
import utils.Screenshot;

public class ProductDetailsPage {

	WebDriver driver;
	Actions actions;
	Screenshot screenshot;

	public ProductDetailsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		screenshot = new Screenshot(driver);
	}

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getIntProperty("explicitWait")));
	private String mainWindow = "";

	@FindBy(css = "svg[stroke='currentColor']")
	WebElement addCloseBtn;

	@FindBy(xpath = "//h1[@class='color-tertiary text-lg font-medium']")
	WebElement productName;

	@FindBy(xpath = "//span[@class='text-xxl font-bold ng-tns-c181-1']")
	WebElement productPrice;

	@FindBy(xpath = "//span[contains(@class,'vip-product-rating')]")
	WebElement productRating;

	@FindBy(xpath = "(//button[@name='Button' and normalize-space()='ADD TO CART'])[2]")
	WebElement addToCartBtn;

	public void switchWindow() {
		mainWindow = driver.getWindowHandle();
		Set<String> windowHandles = driver.getWindowHandles();

		for (String str : windowHandles) {
			if (!str.equals(mainWindow)) {
				driver.switchTo().window(str);
			}
		}
	}

	public void printProductDetails() throws InterruptedException {
		screenshot.takeScreenshot("Product Details Page");
		Thread.sleep(1000);
		System.out.println("\nProduct Name: " + productName.getText());
		System.out.println("Price: " + productPrice.getText());
		System.out.println("Rating :" + productRating.getText());
	}

	public void clickAddToCartBtn() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
		actions.moveToElement(addToCartBtn).perform();
		addToCartBtn.click();
		Thread.sleep(2000);
		screenshot.takeScreenshot("Product Added to Cart");
	}


	public void switchToMainWindow() {
		// Close current window only if it's not the main window
		if (!driver.getWindowHandle().equals(mainWindow)) {
			driver.close();
		}
		driver.switchTo().window(mainWindow);
	}

}

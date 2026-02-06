package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import base.ConfigReader;
import utils.Screenshot;

public class HomePage {
	
	WebDriver driver;	
	Actions actions;
	Screenshot screenshot;
	
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		screenshot = new Screenshot(driver);
	}
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getIntProperty("explicitWait")));
	
	@FindBy(xpath = "//input[@id='search' and @type='text']")
	WebElement searchBar;
	
	@FindBy(xpath = "//div[@class='modal-container']//div[@class='modal-body']")
	WebElement modalPopup;
	
	
	@FindBy(xpath = "//div[@class='modal-body']//a[@class='close-modal']")
	WebElement modalPopupCloseBtn;
	
	@FindBy(xpath = "//li//a[@data-test='giftCard']")
	WebElement giftCardLink;
	
	
	public void handlePopup() {
		try {
			wait.until(ExpectedConditions.visibilityOf(modalPopup));
			System.out.println("Popup window is present");			
			screenshot.takeScreenshot("Modal Popup");
			actions.click(modalPopupCloseBtn).perform();			
		} catch(Exception e) {
			System.out.println("Popup window is not available");
		}		
	}
	
	
	public void searchProduct() {
		searchBar.sendKeys(ConfigReader.getProperty("product"));
		screenshot.takeScreenshot("search product");
		searchBar.sendKeys(Keys.ENTER);
	}	
	
	public void clickGiftCard() {
		giftCardLink.click();
	}
	
	
	
}

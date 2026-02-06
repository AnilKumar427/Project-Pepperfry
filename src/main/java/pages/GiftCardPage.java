
package pages;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.ConfigReader;
import utils.Screenshot;

public class GiftCardPage {

	WebDriver driver;
	Actions actions;
	Screenshot screenshot;
	JavascriptExecutor js;

	public GiftCardPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		screenshot = new Screenshot(driver);
		js = (JavascriptExecutor) driver;
	}

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getIntProperty("explicitWait")));
	@FindBy(xpath = "//img[@alt='Pepperfry Birthday Gift Card']")
	WebElement birthdayCard;
	

	@FindBy(css = "input[formcontrolname='rname']")
	WebElement toNameInput;

	@FindBy(css = "input[formcontrolname='rmob']")
	WebElement toMobileInput;

	@FindBy(css = "input[formcontrolname='rmail']")
	WebElement toEmailInput;

	@FindBy(css = "textarea[formcontrolname='rmsg']")
	WebElement messageBoxInput;

	@FindBy(css = "input[formcontrolname='sname']")
	WebElement fromNameInput;

	@FindBy(css = "input[formcontrolname='smob']")
	WebElement fromMobileInput;

	@FindBy(css = "input[formcontrolname='smail']")
	WebElement fromMailInput;
	
	@FindBy(xpath = "//span[@class='gc-den-card-value' and text()='1000']/parent::*/parent::*//a")
	WebElement denominationBtn;

	@FindBy(xpath = "//label[contains(text(),'close button')]/following-sibling::button")
	WebElement leftdowncloseBtn;

	@FindBy(xpath = "//button[@id='gc-proceed-checkout-btn']")
	WebElement proceedBtn;
	
	@FindBy(css = "svg[stroke='currentColor']")
	WebElement addCloseBtn;
	
	String toName = ConfigReader.getProperty("toName");
	String toMobile = ConfigReader.getProperty("toMobile");
	String toEmail = ConfigReader.getProperty("toEmail");
	
	String fromName = ConfigReader.getProperty("fromName");
	String fromMobile = ConfigReader.getProperty("fromMobile");
	String fromEmail = ConfigReader.getProperty("fromEmail");

	String msg = ConfigReader.getProperty("message");
	
	public void clickBirthdayCard() throws IOException {
		actions.moveToElement(birthdayCard).perform();
		js.executeScript("arguments[0].click()",birthdayCard);
		screenshot.takeScreenshot("Gift Form_Before");
	}
	
	
	public void enterToName() {
		toNameInput.sendKeys(toName);	
	}
	
	public void enterToMobile() {
		toMobileInput.sendKeys(toMobile);
	}
	
	public void enterToEmail() {
		toEmailInput.sendKeys(toEmail);
	}
		
	public void enterFromName() {		
		fromNameInput.sendKeys(fromName);		
	}
	
	public void enterFromMobile() {
		fromMobileInput.sendKeys(fromMobile);	
	}
	
	public void enterFromEmail() {
		fromMailInput.sendKeys(fromEmail);
	}
	
		
	public void enterMessage() {		
		messageBoxInput.sendKeys(msg);		
	}
	
	public void selectDenomination() {
		actions.moveToElement(denominationBtn).perform();
		js.executeScript("arguments[0].click()", denominationBtn);
	}	
	
	public void clickProceedBtn() throws IOException {
		screenshot.takeScreenshot("Gift Form_After");
		proceedBtn.click();
	}
	
	public void closeAdd() {					
		try {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(addCloseBtn));
			js.executeScript("arguments[0].click()", addCloseBtn);
		} catch(Exception e) {
			System.out.println("Add-Popup is not available");
		}
	}

}

package pages;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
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

public class ProductsPage {
	
	WebDriver driver;	
	Actions actions;
	JavascriptExecutor js;
	Screenshot screenshot;
	
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		js = (JavascriptExecutor) driver;
		screenshot = new Screenshot(driver);
	}
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getIntProperty("explicitWait")));	
	
	@FindBy(xpath = "clip-product-listing-container container ng-star-inserted")
	WebElement productsSection;
	
	@FindBy(xpath="(//*[normalize-space()='More Filters'])[2]")
	WebElement filtersBtn;	

	@FindBy(xpath = "//div[@class='product-details marginBottom-4']//h2")
	List<WebElement> productsTitle;	
	
	@FindBy(xpath = "//*[@class='panel-title' and normalize-space()='Price']")
	WebElement priceFilter;
	
	@FindBy(xpath = "//div[@class='input-wrap']//input[@type='number' and @maxlength='2']")
	WebElement minPriceFilter;
	
	@FindBy(xpath = "//div[@class='input-wrap']//input[@type='number' and @maxlength='3']")
	WebElement maxPriceFilter;
	
	@FindBy(xpath = "//*[@id='Button' and normalize-space()='APPLY']")
	WebElement applyFilterBtn;
	
	@FindBy(xpath = "//span[contains(@class,'product-offer-price')]")
	List<WebElement> productsPrice;	
		
	@FindBy(xpath = "//div[@class='image-cls-container ng-star-inserted']//img[@loading='lazy']")
	List<WebElement> productsCard;
	
	@FindBy(xpath = "//li//a[@data-test='giftCard']")
	WebElement giftCardLink;
	
	@FindBy(xpath = "//input[@id='search' and @type='text']")
	WebElement searchBar;
	
	@FindBy(xpath = "//img[@alt='Pepperfry Birthday Gift Card']")
	WebElement birthdayCard;

	public void printProducts() {
		try {								
			for(int i=0; i<3; i++) {				
				System.out.println(productsTitle.get(i).getText());
			}
			
		}catch(Exception e) {
			System.out.println("Failed to print");			
		}
	}
	
	
	public void clickFiltersButton() {		
		try {
			actions.scrollByAmount(0, 600).perform();
			wait.until(ExpectedConditions.visibilityOf(filtersBtn));
			js.executeScript("arguments[0].click();", filtersBtn);				
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
	
	
	public void priceFilter() throws IOException, InterruptedException {
		priceFilter.click();
		minPriceFilter.clear();
		Thread.sleep(1000);
		minPriceFilter.sendKeys(ConfigReader.getProperty("min"));
		maxPriceFilter.clear();
		maxPriceFilter.sendKeys(ConfigReader.getProperty("max"));
		screenshot.takeScreenshot("Apply Filters");
		Thread.sleep(1000);
		applyFilterBtn.click();		
		System.out.println("Filters Applied");
	}
	
	
	public void clickProductCard() {
		try {
			int productNo = ConfigReader.getIntProperty("productNo") - 1;
			actions.scrollByAmount(0, 600).perform();
			wait.until(ExpectedConditions.elementToBeClickable(productsCard.getFirst()));	
			screenshot.takeScreenshot("Products Page");
			productsCard.get(productNo).click();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

		
	public void searchProduct() throws IOException {
		actions.moveToElement(searchBar).perform();
		searchBar.sendKeys(ConfigReader.getProperty("product2"));
		screenshot.takeScreenshot("Search Products");
		searchBar.sendKeys(Keys.ENTER);
	}	
		
	
	public void clickGiftCard() {
		actions.scrollByAmount(0, -600).perform();
		wait.until(ExpectedConditions.elementToBeClickable(giftCardLink)).click();
		actions.moveToElement(birthdayCard).perform();
	}
	
	public List<Integer> returnProductPricesList() {
		List<Integer> productPriceList = new ArrayList<Integer>();
		
		for(WebElement item: productsPrice) {
			String priceText = item.getText().trim().substring(1).replace(",", "");
			int price = Integer.parseInt(priceText);
			productPriceList.add(price);
		}		
		return productPriceList;		
	}
	
	
}

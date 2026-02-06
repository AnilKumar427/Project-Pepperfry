package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.Screenshot;

public class CartPage {
	
	WebDriver driver;	
	Actions actions;
	Screenshot screenshot;
	String YouPayText;
	
	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		screenshot = new Screenshot(driver);
	}
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	
	@FindBy(xpath = "//div[@data-test='checkoutCartTittle']")
	WebElement cartTitle;
	
	@FindBy(xpath = "//*[@data-test='productCardContainer']")
	List<WebElement> cartProducts;
	
	@FindBy(xpath = "//span[@data-test='cardPriceItmPrice']")
	List<WebElement> itemPrices;
	
	@FindBy(xpath = "(//span[@class='heading-lg'])[2]")
	WebElement youPay;
	
	
	public List<Double> returnTotalPriceList() {
		List<Double> priceList = new ArrayList<Double>();
		
		for(WebElement price : itemPrices) {			
			double currItemPrice = Double.parseDouble(price.getText().trim().replace(",","").substring(1));
			priceList.add(currItemPrice);
			System.out.println(currItemPrice);
		}
		
		YouPayText = youPay.getText().trim().replace(",","").substring(1);	
		
		double youPay = Double.parseDouble(YouPayText);		
		priceList.add(youPay);
		System.out.println("inpage youpay text"+youPay);
		
		System.out.println("inpage"+priceList);
		return priceList;		
	}

}

package pages;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.ConfigReader;
import utils.ExcelWriter;
import utils.Screenshot;

public class FindStorePage {
	WebDriver driver;	
	Actions actions;
	JavascriptExecutor js;
	Screenshot screenshot;
	private String mainWindow = "";
	
	public FindStorePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		actions = new Actions(driver);
		js = (JavascriptExecutor) driver;
		screenshot = new Screenshot(driver);
	}
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getIntProperty("explicitWait")));
	
	@FindBy(xpath = "//input[@id='searchVal']")
	WebElement searchBox;
	
	@FindBy(xpath = "(//ul[@class='studio-walk-in-input-wrp__predictions-list ng-star-inserted']/li)[1]")
	WebElement dropdownItem;
	
	@FindBy(xpath = "//h3[@class='heading text-lg font-bold text-truncate']")
	List<WebElement> StoreNames;
	
	@FindBy(xpath = "//button[@id='Button']//span[contains(text(), '0') or starts-with(text(),'8')]")
    List<WebElement> StoreContacts;

	@FindBy(xpath = "//div[@class='sub-heading text-xs font-medium color-tertiary text-truncate-3']")
	List<WebElement> Locations;

	@FindBy(xpath = "//div[@class='studio-walk-in-wrapper']")
	WebElement storesContainer;
		
	@FindBy(xpath = "//span[@class='color-orange']")
	WebElement resultText;
	
	@FindBy(xpath = "//a//img[@alt='studio icon']")  
    WebElement findStoreIcon;
	
	public void clickOnFindStore() throws InterruptedException {
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,0)");
		js.executeScript("arguments[0].click()", findStoreIcon);

	}

	public void searchLocation() throws InterruptedException, IOException {     
	    actions.moveToElement(searchBox).perform();
	    searchBox.clear();
	    driver.navigate().refresh();
	    searchBox.clear();  
	    wait.until(ExpectedConditions.attributeToBe(searchBox, "value", ""));

	    String storeLocation = ConfigReader.getProperty("storeLocationSynonyms");
	    
	    String firstName = storeLocation.split("\\s+")[0]; // split by space, take first word

	    searchBox.sendKeys(firstName);
	    wait.until(ExpectedConditions.elementToBeClickable(dropdownItem)).click(); 
	}

	
		
	List<String> addressList = new ArrayList<String>();
	List<String> storeNameList = new ArrayList<String>();
	List<String> storeContactList = new ArrayList<String>();
	
	public List<String> returnStoreAdressList() throws InterruptedException {
		Thread.sleep(2000);
		for (int i = 0; i < Locations.size(); i++) {            
			String storeName = StoreNames.get(i).getText();
            String storeAddress = Locations.get(i).getAttribute("innerText").trim();
            String stroeContact = StoreContacts.get(i).getText();
            
            storeNameList.add(storeName);
            addressList.add(storeAddress);
            storeContactList.add(stroeContact);   
        }
		
		return addressList;	
	}
	
	

	public void saveStoreDataToExcel() throws FileNotFoundException, IOException {
	    int n = addressList.size();             

	    String[][] data = new String[n + 1][3];     
	    // Header row
	    data[0][0] = "Store Name";
	    data[0][1] = "Address";
	    data[0][2] = "Contact";

	    // Fill store rows
	    for (int i = 0; i < n; i++) {               
	        data[i+1][0] = storeNameList.get(i);
	        data[i+1][1] = addressList.get(i);
	        data[i+1][2] = storeContactList.get(i);             
	    }

	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
	    String timestamp = LocalDateTime.now().format(formatter);

	    String filePath = ConfigReader.getProperty("excelPath") + "StoreDetails_" + timestamp + ".xlsx";
	    ExcelWriter.writeData(filePath, data);
	}


	public void switchWindow() throws IOException {
		mainWindow = driver.getWindowHandle();
					
		new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.getWindowHandles().size() > 1);
	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(mainWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
					
	}
	
}

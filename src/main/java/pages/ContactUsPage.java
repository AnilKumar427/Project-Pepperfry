package pages;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.Screenshot;

public class ContactUsPage {
    WebDriver driver;   
    Actions actions;
    WebDriverWait wait;
    Screenshot screenshot;
    JavascriptExecutor js;

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        actions = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        screenshot = new Screenshot(driver);
        js = (JavascriptExecutor) driver;
    }
	
    @FindBy(xpath="//div[@class='accept-card-icon']/descendant::img")
    private List<WebElement> allcards;

    @FindBy(xpath="//div[@class='social-icon-wrapper']/descendant::img")
    private
    List<WebElement> allAppicons;
    
    @FindBy(xpath="//li[@class='hd-list-item uppercase'][6]/a")
    WebElement navlinkcontactus;
    
    @FindBy(xpath="//div[@class=\"contact\"]/descendant::img")
    List<WebElement> contactusways;
    
    
    
    public void clickonNavBarLink() throws IOException {
    	actions.moveToElement(navlinkcontactus).perform();
    	navlinkcontactus.click();
    }
    
    public void scrollToFooter() throws IOException {
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }
    
    public void printCards() {    	
    	System.out.println("\n\n Payments Accepted through:");
        for(WebElement card : getAllcards()) {
        	actions.moveToElement(card).perform();
            System.out.println(card.getAttribute("alt"));
        }
    }

    
    public void printSocialConnectApps() {
    	System.out.println("\n\nConnect us on:");
        for(WebElement appicon : getAllAppicons()) {
            System.out.println(appicon.getAttribute("alt"));
        }
    }
    
	public List<WebElement> getAllcards() {
		return allcards;
	}
	
	public List<WebElement> getAllAppicons() {
		return allAppicons;
	}
	
	
	public void printcontactAvailableWaysOnThepage() {
		int inc=0;
		for(WebElement ele:contactusways) {
			if(ele.isDisplayed()) {
				inc++;
				System.out.println("img"+inc+" is displayed");
			}
			else {
				System.out.println("contact us image is not displayed");
			}
		}
	}
	
}

package runner;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.ConfigReader;
import base.DriverSetup;
import pages.CartPage;
import pages.ContactUsPage;
import pages.FindStorePage;
import pages.GiftCardPage;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.Screenshot;

public class PepperfryTestNG {

    private static final Logger logger = LogManager.getLogger(PepperfryTestNG.class);

    WebDriver driver;
    Screenshot screenshot;
    HomePage home;
    ProductsPage products;
    ProductDetailsPage detailsPage;
    GiftCardPage gift;
    CartPage cart;
    ContactUsPage contact;
    FindStorePage store;
    private List<Integer> capturedProductPrices;

    
    @BeforeClass
    @Parameters({"browser"})
    public void setUp(String browser) throws IOException {
        driver = DriverSetup.getDriver(browser);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getIntProperty("implicitWait")));
        home = new HomePage(driver);
        products = new ProductsPage(driver);
        detailsPage = new ProductDetailsPage(driver);
        gift = new GiftCardPage(driver);
        cart = new CartPage(driver);
        contact = new ContactUsPage(driver);
        store = new FindStorePage(driver);
        screenshot = new Screenshot(driver);
        logger.info("\n\n\n****Driver setup successful, landing page screenshot captured.****");
    }

    @Test(priority = 1)
    public void endToEndFlow() throws Exception {
       
    	logger.info("****Starting End-to-End Flow Test****");
    	screenshot.takeScreenshot("Landing Page");
        String expectedTitle = ConfigReader.getProperty("expectedTitle");
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch!");
        logger.info("****Page title validated successfully: {}****", actualTitle);

        home.handlePopup();
        home.searchProduct();
        logger.info("****Product search completed.****");

        Thread.sleep(2000);
        products.clickFiltersButton();
        products.priceFilter();
        capturedProductPrices = products.returnProductPricesList();
        logger.info("****Captured product prices: {}****", capturedProductPrices);

        products.printProducts();
        products.clickProductCard();
        logger.info("****Navigated to product details page.****");

        detailsPage.switchWindow();
        detailsPage.printProductDetails();
        detailsPage.clickAddToCartBtn();
        detailsPage.switchToMainWindow();
        logger.info("****Product added to cart and switched back to main window.****");

        products.clickGiftCard();
        gift.clickBirthdayCard();
        gift.enterToName();
        gift.enterToMobile();
        gift.enterToEmail();
        gift.enterFromName();
        gift.enterFromMobile();
        gift.enterFromEmail();
        gift.enterMessage();
        gift.selectDenomination();
        gift.clickProceedBtn();
        logger.info("****Gift card form filled and submitted.****");

        cart.returnTotalPriceList();
        logger.info("****Cart validated successfully.****");
    }

    @Test(priority = 2)
    public void validateProductPricesList() {
        logger.info("****Validating product prices list.****");
        List<Integer> productPrices = capturedProductPrices;

        if (productPrices.isEmpty()) {
            logger.warn("****Product list is empty to validate.****");
            Assert.fail("Product list is empty to validate.");
        }

        int min = Integer.parseInt(ConfigReader.getProperty("min"));
        int max = Integer.parseInt(ConfigReader.getProperty("max"));
        for (int price : productPrices) {
            Assert.assertTrue(price >= min && price <= max,
                    "Product price out of range: " + price);
        }
        logger.info("****Product prices validated successfully: {}****", productPrices);
    }

    @Test(dependsOnMethods = "endToEndFlow", priority = 3)
    public void validateCartTotalPriceList() throws InterruptedException {
        logger.info("****Validating cart total price list.****");
        List<Double> priceList = cart.returnTotalPriceList();
        Thread.sleep(2000);

        logger.info("****Cart Item Prices + YouPay: {}****", priceList);

        double sum = 0;
        for (int i = 0; i < priceList.size() - 1; i++) {
            sum += priceList.get(i);
        }
        Assert.assertEquals(priceList.get(priceList.size() - 1).doubleValue(), sum,
                "YouPay does not match sum of item prices!");
        logger.info("****Cart total validated successfully.****");
    }

    @Test(priority = 4)
    public void contactUsAndFindStoreFlow() throws Exception {
        driver.navigate().back();
        logger.info("****Navigating to Contact Us page.****");

        contact.clickonNavBarLink();
        screenshot.takeScreenshot("ContactUsPage");
        logger.info("****Contact Us page screenshot captured.****");

        contact.scrollToFooter();
        contact.printCards();
        contact.printSocialConnectApps();
        contact.printcontactAvailableWaysOnThepage();
        logger.info("****Footer details printed successfully.****");

        store.clickOnFindStore();
        store.switchWindow();
        logger.info("****Navigated to Find Store page.****");
        screenshot.takeScreenshot("FindStore Page");  //
        store.searchLocation();
        screenshot.takeScreenshot("StoreSearchResults");
        logger.info("****Store search results screenshot captured.****");

        store.returnStoreAdressList();
        store.saveStoreDataToExcel();
        logger.info("****Store details saved to Excel.****");
    }

    @Test(priority = 5)
    public void validateStoreAddressList() throws InterruptedException {
        logger.info("****Validating store address list.****");
        List<String> storeAddresses = store.returnStoreAdressList();

        String synonymsProperty = ConfigReader.getProperty("storeLocationSynonyms").toLowerCase();
        String[] synonyms = synonymsProperty.split(",");

        boolean allMatch = true;
        for (String address : storeAddresses) {
            String addrLower = address.toLowerCase();
            boolean matchesAny = false;

            // Check against all synonyms from config
            for (String synonym : synonyms) {
                if (addrLower.contains(synonym.trim())) {
                    matchesAny = true;
                    break;
                }
            }

            if (!matchesAny) {
                allMatch = false;
                System.out.println("Address not from searched location: " + address);
                logger.info("Address not from searched location: {}", address);
                break; // stop once we find a mismatch
            }
        }

        Assert.assertTrue(allMatch, "Not all store addresses contain location synonyms: " + synonymsProperty);
        if (allMatch) {
            logger.info("****All store addresses contain one of '{}'****", synonymsProperty);
        }
    }



    @AfterClass
    public void tearDown() {
        DriverSetup.closeDriver(driver);
        logger.info("****Driver closed successfully.****");
    }
}


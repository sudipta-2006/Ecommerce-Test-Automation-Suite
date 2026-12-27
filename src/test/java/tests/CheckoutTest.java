
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import listeners.ResultsListener;
import page.LoginPage;
import page.InventoryPage;
import page.CheckoutPage;
import utils.DemoController;

@Listeners(ResultsListener.class)
public class CheckoutTest {

    WebDriver driver;
    public WebDriver getDriver() {  //LoginTest has a getDriver() method, which allows the ResultsListener to access the browser.
        return driver;
    }

    @BeforeMethod
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        if ("true".equalsIgnoreCase(System.getenv("CI"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        DemoController.pause();

        // Login using LoginPage
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        DemoController.pause();
    }

    @Test
    public void completeCheckoutTest() {

        // Add product and open cart
        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.addBackpack();
        inventoryPage.openCart();

        // Checkout operations
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.clickCheckout();

        checkoutPage.enterCustomerInformation(
                "Sudipta",
                "Adhikari",
                "700001"
        );

        checkoutPage.clickContinue();
        DemoController.pause();

        // Verify checkout overview
        Assert.assertTrue(
                checkoutPage.isOverviewPage(),
                "Checkout overview page did not open!"
        );

        // Finish order
        checkoutPage.clickFinish();

        // Verify order confirmation
        String confirmationMessage =
                checkoutPage.getConfirmationMessage();

        Assert.assertEquals(
                confirmationMessage,
                "Thank you for your order!",
                "Order confirmation message is incorrect!"
        );
//        Assert.fail("DEMO: Testing Checkout failure screenshot");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}

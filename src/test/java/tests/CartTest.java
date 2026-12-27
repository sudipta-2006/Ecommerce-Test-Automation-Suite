
package tests;


import utils.DemoController;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import listeners.ResultsListener;
import page.InventoryPage;
import page.LoginPage;
import page.CartPage;


@Listeners(ResultsListener.class)
public class CartTest {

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
        driver.get("https://www.saucedemo.com/");

        // Login using LoginPage
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        DemoController.pause();
    }


    @Test
    public void addProductToCartTest() {

        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Add product and open cart
        inventoryPage.addBackpack();
        inventoryPage.openCart();

        // Verify product is present
        String productName = cartPage.getProductName();

        Assert.assertEquals(
                productName,
                "Sauce Labs Backpack",
                "Product was not added to the cart!"
        );

        // Verify cart quantity
        String cartQuantity = cartPage.getCartQuantity();

        Assert.assertEquals(
                cartQuantity,
                "1",
                "Cart quantity is incorrect!"
        );
 //       TEMPORARY: Verify failure screenshot
//        Assert.fail("Intentional failure for screenshot verification");
    }



    @Test
    public void removeProductFromCartTest() {

        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        inventoryPage.addBackpack();
        inventoryPage.openCart();

        DemoController.pause();

        // Remove product
        cartPage.removeBackpack();

        // Verify cart is empty
        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty after removing product!"
        );

        // Verify cart badge is gone
        Assert.assertFalse(
                cartPage.isCartBadgeDisplayed(),
                "Cart quantity badge is still displayed!"
        );

        // TEMPORARY: Verify failure screenshot
//        Assert.fail("Intentional failure for screenshot verification");
    }




    @Test
    public void multipleProductsInCartTest() {

        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Add two products
        inventoryPage.addBackpack();
        inventoryPage.addBikeLight();

        DemoController.pause();

        // Open cart
        inventoryPage.openCart();

        // Verify two products
        int productCount = cartPage.getCartItemCount();

        Assert.assertEquals(
                productCount,
                2,
                "Two products were not added to the cart!"
        );

        // Verify cart quantity
        String cartQuantity = cartPage.getCartQuantity();

        Assert.assertEquals(
                cartQuantity,
                "2",
                "Cart quantity is incorrect!"
        );
        // TEMPORARY: Verify failure screenshot
//        Assert.fail("Intentional failure for screenshot verification");
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}

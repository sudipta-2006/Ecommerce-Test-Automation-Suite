package tests;

import utils.DemoController;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Listeners;
import listeners.ResultsListener;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page.LoginPage;

@Listeners(ResultsListener.class)
public class LoginTest {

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
        DemoController.pause();

        System.out.println("Browser opened.");
    }

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        DemoController.pause();

        Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Login was not successful"
        );

//        Assert.fail("Intentional failure for screenshot verification");

        System.out.println("Valid login test passed!");
    }

    @Test
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("wrong_user");
        loginPage.enterPassword("wrong_password");
        loginPage.clickLogin();
        DemoController.pause();


        String errorMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                errorMessage.contains(
                        "Username and password do not match"
                ),
                "Expected login error was not displayed"
        );
//        Assert.fail("Intentional failure for screenshot verification");

        System.out.println("Invalid login test passed!");
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }

        System.out.println("Browser closed.");
    }
}


package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.interactions.Actions;

public class InventoryPage {

    WebDriver driver;
    WebDriverWait wait;

    // Product locators
    By backpack = By.id("add-to-cart-sauce-labs-backpack");
    By bikeLight = By.id("add-to-cart-sauce-labs-bike-light");

    // Shopping cart locator
    By shoppingCart = By.className("shopping_cart_link");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Add backpack
    public void addBackpack() {
        wait.until(ExpectedConditions.elementToBeClickable(backpack)).click();
    }

    // Add bike light
    public void addBikeLight() {
        wait.until(ExpectedConditions.elementToBeClickable(bikeLight)).click();
    }

    // Open cart

    public void openCart() {

        WebElement cart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(shoppingCart)
        );

        System.out.println("Cart element: " + cart.getTagName());
        System.out.println("Cart href: " + cart.getAttribute("href"));
        System.out.println("Cart HTML: " + cart.getAttribute("outerHTML"));

//        cart.click();
        new Actions(driver)
                .moveToElement(cart)
                .click()
                .perform();

        wait.until(ExpectedConditions.urlContains("cart.html"));

        System.out.println("Cart page opened successfully!");
    }

}

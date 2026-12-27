
package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;  ///VVI imp You also learned why WebDriverWait matters: Selenium must wait for the application to be ready instead of assuming every action happens instantly.

    // Cart page locators
    By backpack = By.className("inventory_item_name");
    By removeBackpack = By.id("remove-sauce-labs-backpack");
    By cartItems = By.className("cart_item");
    By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Remove backpack from cart
    public void removeBackpack() {
        wait.until(ExpectedConditions.elementToBeClickable(removeBackpack)).click();
    }

    // Get product name
    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(backpack)).getText();
    }

    // Get total products in cart
    public int getCartItemCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));
        return driver.findElements(cartItems).size();
    }

    // Check whether cart is empty
    public boolean isCartEmpty() {
        return driver.findElements(cartItems).isEmpty();
    }

    // Check whether cart badge is displayed
    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    // Get cart quantity
    public String getCartQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }
}

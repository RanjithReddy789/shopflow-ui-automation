package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartItems = By.className("cart_item");

    public CartPage(WebDriver driver) { super(driver); }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public int getCartItemCount() { return driver.findElements(cartItems).size(); }
}

package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {
    private final By title = By.cssSelector(".title");
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By firstAddButton = By.cssSelector(".inventory_item button");

    public InventoryPage(WebDriver driver) { super(driver); }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText().equals("Products");
    }

    public int getProductCount() { return driver.findElements(inventoryItems).size(); }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstAddButton)).click();
    }
}

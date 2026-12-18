package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends BaseTest {
    @Test
    public void inventoryDisplaysProducts() {
        new LoginPage(driver).open();
        new LoginPage(driver).loginAs("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertTrue(inventory.isLoaded());
        Assert.assertTrue(inventory.getProductCount() > 0, "Inventory should contain products");
    }
}

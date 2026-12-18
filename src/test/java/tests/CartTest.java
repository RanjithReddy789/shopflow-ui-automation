package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends BaseTest {
    @Test
    public void userCanAddProductToCart() {
        new LoginPage(driver).open();
        new LoginPage(driver).loginAs("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        inventory.addFirstProductToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();
        Assert.assertEquals(cart.getCartItemCount(), 1, "Cart should contain one item");
    }
}

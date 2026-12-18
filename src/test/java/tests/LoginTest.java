package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	// Added login test validation in feature branch
    @Test
    public void validUserCanLogin() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.loginAs("standard_user", "secret_sauce");

        Assert.assertTrue(new InventoryPage(driver).isLoaded(),
                "Expected Products page after successful login");
    }

    @Test
    public void invalidPasswordShowsError() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.loginAs("standard_user", "wrong_password");

        Assert.assertTrue(login.getErrorMessage().contains("Username and password do not match"),
                "Expected invalid credentials error");
    }
}

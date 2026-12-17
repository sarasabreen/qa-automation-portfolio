package com.sarasabreen.qa.tests;

import com.sarasabreen.qa.base.BaseTest;
import com.sarasabreen.qa.config.ConfigReader;
import com.sarasabreen.qa.pages.InventoryPage;
import com.sarasabreen.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Valid standard user can log in and see the inventory page")
    public void validLoginNavigatesToInventory() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        InventoryPage inventoryPage = loginPage.loginAsStandardUser();

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should load after valid login");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains("inventory.html"));
    }

    @Test(description = "Invalid password shows a clear error message")
    public void invalidPasswordShowsError() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        loginPage.attemptLogin(ConfigReader.get("standard.username"), "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"),
                "Expected credentials mismatch error message");
    }

    @Test(description = "Locked out user is informed that the account is locked")
    public void lockedOutUserShowsError() {
        LoginPage loginPage = new LoginPage(getDriver()).open();
        loginPage.attemptLogin(ConfigReader.get("locked.username"), ConfigReader.get("standard.password"));

        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Expected locked-out user error message");
    }
}

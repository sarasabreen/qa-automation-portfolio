package com.sarasabreen.qa.tests;

import com.sarasabreen.qa.base.BaseTest;
import com.sarasabreen.qa.pages.InventoryPage;
import com.sarasabreen.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod(alwaysRun = true)
    public void loginAndOpenInventory() {
        inventoryPage = new LoginPage(getDriver()).open().loginAsStandardUser();
        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should be loaded");
    }

    @Test(description = "Inventory page lists six products")
    public void inventoryDisplaysSixProducts() {
        Assert.assertEquals(inventoryPage.getItemCount(), 6, "SauceDemo should show 6 products");
    }

    @Test(description = "Products can be sorted by name Z to A")
    public void sortByNameZToA() {
        inventoryPage.sortBy("Name (Z to A)");
        List<String> actual = inventoryPage.getItemNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Comparator.reverseOrder());

        Assert.assertEquals(actual, expected, "Products should be sorted in reverse alphabetical order");
    }

    @Test(description = "Products can be sorted by price low to high")
    public void sortByPriceLowToHigh() {
        inventoryPage.sortBy("Price (low to high)");
        List<Double> actual = inventoryPage.getItemPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Comparator.naturalOrder());

        Assert.assertEquals(actual, expected, "Products should be sorted by ascending price");
    }
}

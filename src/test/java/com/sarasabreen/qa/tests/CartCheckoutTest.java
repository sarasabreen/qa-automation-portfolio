package com.sarasabreen.qa.tests;

import com.sarasabreen.qa.base.BaseTest;
import com.sarasabreen.qa.pages.CartPage;
import com.sarasabreen.qa.pages.CheckoutPage;
import com.sarasabreen.qa.pages.InventoryPage;
import com.sarasabreen.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartCheckoutTest extends BaseTest {

    @Test(description = "Adding a product updates the cart badge and shows the item in the cart")
    public void addingItemUpdatesCart() {
        InventoryPage inventoryPage = new LoginPage(getDriver()).open().loginAsStandardUser();
        String firstItemName = inventoryPage.getFirstItemName();

        inventoryPage.addFirstItemToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1", "Cart badge should show 1 item");

        CartPage cartPage = inventoryPage.goToCart();
        List<String> cartItems = cartPage.getItemNames();

        Assert.assertEquals(cartPage.getItemCount(), 1, "Cart should contain one item");
        Assert.assertTrue(cartItems.contains(firstItemName), "Cart should contain the added product");
    }

    @Test(description = "A standard user can complete the full checkout flow")
    public void completeCheckoutFlow() {
        InventoryPage inventoryPage = new LoginPage(getDriver()).open().loginAsStandardUser();
        inventoryPage.addFirstItemToCart();

        CheckoutPage checkoutPage = inventoryPage.goToCart().proceedToCheckout();
        checkoutPage.enterCustomerDetails("Sara", "Sabreen", "10115")
                .continueToOverview()
                .finishOrder();

        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!",
                "Order confirmation message should be displayed");
    }
}

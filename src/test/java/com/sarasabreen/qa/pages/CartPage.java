package com.sarasabreen.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By cartBadge = By.className("shopping_cart_badge");

    public CartPage(WebDriver driver) {
        super(driver);
        waitForVisible(By.className("cart_list"));
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public CheckoutPage proceedToCheckout() {
        click(checkoutButton);
        return new CheckoutPage(driver);
    }

    public InventoryPage continueShopping() {
        click(continueShoppingButton);
        return new InventoryPage(driver);
    }
}

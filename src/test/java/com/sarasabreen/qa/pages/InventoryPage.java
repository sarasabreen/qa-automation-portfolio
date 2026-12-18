package com.sarasabreen.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By inventoryItems = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By sortDropdown = By.className("product_sort_container");
    private final By firstAddToCartButton = By.cssSelector("button[data-test^='add-to-cart']");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForVisible(pageTitle).isDisplayed() && driver.getCurrentUrl().contains("inventory.html");
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public List<Double> getItemPrices() {
        return driver.findElements(itemPrices).stream()
                .map(WebElement::getText)
                .map(text -> Double.parseDouble(text.replace("$", "").trim()))
                .toList();
    }

    public String getFirstItemName() {
        List<WebElement> names = driver.findElements(itemNames);
        if (names.isEmpty()) {
            throw new IllegalStateException("No inventory items found");
        }
        return names.get(0).getText().trim();
    }

    public InventoryPage sortBy(String visibleText) {
        selectByVisibleText(sortDropdown, visibleText);
        return this;
    }

    public InventoryPage addFirstItemToCart() {
        List<WebElement> buttons = driver.findElements(firstAddToCartButton);
        if (buttons.isEmpty()) {
            throw new IllegalStateException("No add-to-cart buttons found");
        }
        buttons.get(0).click();
        // Wait until React has persisted the cart state: the button changes to Remove
        // and the cart badge is visible before any navigation happens.
        wait.until(ExpectedConditions.attributeContains(
                By.cssSelector("button[data-test^='remove']"), "data-test", "remove"));
        waitForVisible(cartBadge);
        return this;
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public CartPage goToCart() {
        click(cartLink);
        try {
            wait.until(ExpectedConditions.urlContains("cart.html"));
        } catch (TimeoutException clickDidNotNavigate) {
            jsClick(cartLink);
            wait.until(ExpectedConditions.urlContains("cart.html"));
        }
        return new CartPage(driver);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

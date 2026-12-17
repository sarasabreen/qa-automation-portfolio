package com.sarasabreen.qa.pages;

import com.sarasabreen.qa.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(ConfigReader.get("base.url"));
        waitForVisible(usernameInput);
        return this;
    }

    public InventoryPage loginAsStandardUser() {
        return login(ConfigReader.get("standard.username"), ConfigReader.get("standard.password"));
    }

    public InventoryPage login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        return new InventoryPage(driver);
    }

    public LoginPage attemptLogin(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginButtonVisible() {
        return waitForVisible(loginButton).isDisplayed();
    }
}

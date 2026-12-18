package com.sarasabreen.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

public class CheckoutPage extends BasePage {

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private String firstName;
    private String lastName;
    private String postalCode;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        waitForVisible(firstNameInput);
    }

    public CheckoutPage enterCustomerDetails(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
        fillCustomerFields();
        return this;
    }

    private void fillCustomerFields() {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(postalCodeInput, postalCode);
    }

    public CheckoutPage continueToOverview() {
        click(continueButton);
        try {
            wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
        } catch (TimeoutException raceOrValidationError) {
            // React may not have registered a value or the click on the first pass; re-enter and retry.
            fillCustomerFields();
            jsClick(continueButton);
            wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
        }
        return this;
    }

    public CheckoutPage finishOrder() {
        click(finishButton);
        try {
            wait.until(ExpectedConditions.urlContains("checkout-complete.html"));
        } catch (TimeoutException clickDidNotNavigate) {
            jsClick(finishButton);
            wait.until(ExpectedConditions.urlContains("checkout-complete.html"));
        }
        return this;
    }

    public String getCompleteHeader() {
        return getText(completeHeader);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}

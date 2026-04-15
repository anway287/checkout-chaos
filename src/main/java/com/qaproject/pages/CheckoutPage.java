package com.qaproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for SauceDemo Checkout flow (step one and order complete).
 */
public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement orderConfirmationHeader;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    public CheckoutPage fillShippingInfo(String firstName, String lastName, String zip) {
        waitForClickable(firstNameField).clear();
        firstNameField.sendKeys(firstName);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        postalCodeField.clear();
        postalCodeField.sendKeys(zip);
        return this;
    }

    public CheckoutPage clickContinue() {
        waitForClickable(continueButton).click();
        return this;
    }

    public CheckoutPage clickFinish() {
        waitForClickable(finishButton).click();
        return this;
    }

    public String getOrderConfirmationText() {
        return waitForVisible(By.className("complete-header")).getText();
    }

    public boolean isOrderConfirmed() {
        try {
            return orderConfirmationHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return waitForClickable(errorMessage).getText();
    }
}

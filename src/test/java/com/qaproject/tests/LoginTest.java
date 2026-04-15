package com.qaproject.tests;

import com.qaproject.pages.InventoryPage;
import com.qaproject.pages.LoginPage;
import com.qaproject.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test suite for Login functionality on SauceDemo.
 *
 * Test cases:
 *  - Valid login lands on inventory page
 *  - Locked-out user sees error
 *  - Wrong password shows error
 *  - Empty credentials shows error
 */
public class LoginTest extends BaseTest {

    @Test(description = "Valid user can log in and reach the Products page")
    public void validUserCanLogin() {
        LoginPage loginPage = new LoginPage().open(ConfigReader.getBaseUrl());
        InventoryPage inventoryPage = loginPage
                .enterUsername(ConfigReader.getValidUsername())
                .enterPassword(ConfigReader.getValidPassword())
                .clickLogin();

        Assert.assertEquals(inventoryPage.getPageHeading(), "Products",
                "Should land on Products page after login");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "URL should contain 'inventory'");
    }

    @Test(description = "Locked-out user sees an error message")
    public void lockedOutUserCannotLogin() {
        LoginPage loginPage = new LoginPage().open(ConfigReader.getBaseUrl());
        loginPage.enterUsername(ConfigReader.getLockedUsername())
                 .enterPassword(ConfigReader.getValidPassword())
                 .clickLoginExpectingFailure();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be visible");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Error should mention 'locked out'");
    }

    @Test(description = "Wrong password shows error message")
    public void wrongPasswordShowsError() {
        LoginPage loginPage = new LoginPage().open(ConfigReader.getBaseUrl());
        loginPage.enterUsername(ConfigReader.getValidUsername())
                 .enterPassword("wrongpassword123")
                 .clickLoginExpectingFailure();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be visible");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Error should indicate credential mismatch");
    }

    @Test(description = "Empty credentials shows validation error")
    public void emptyCredentialsShowsError() {
        LoginPage loginPage = new LoginPage().open(ConfigReader.getBaseUrl());
        loginPage.clickLoginExpectingFailure();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be visible");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"),
                "Error should say username is required");
    }
}

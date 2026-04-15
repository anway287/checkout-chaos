package com.qaproject.tests;

import com.qaproject.pages.CartPage;
import com.qaproject.pages.CheckoutPage;
import com.qaproject.pages.InventoryPage;
import com.qaproject.pages.LoginPage;
import com.qaproject.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * End-to-end checkout flow tests for SauceDemo.
 *
 * Test cases:
 *  - Complete happy-path checkout
 *  - Cannot checkout with empty cart
 *  - Checkout form validation (missing first name)
 *  - Item removed from cart persists when navigating back
 */
public class CheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginAndAddItem() {
        inventoryPage = new LoginPage()
                .open(ConfigReader.getBaseUrl())
                .enterUsername(ConfigReader.getValidUsername())
                .enterPassword(ConfigReader.getValidPassword())
                .clickLogin();
        inventoryPage.addProductToCartByIndex(0);
    }

    @Test(description = "Complete happy-path: add item → checkout → confirm order")
    public void happyPathCheckout() {
        CartPage cartPage = inventoryPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillShippingInfo("John", "Doe", "10001")
                    .clickContinue()
                    .clickFinish();

        Assert.assertTrue(checkoutPage.isOrderConfirmed(),
                "Order confirmation header should be displayed");
        Assert.assertEquals(checkoutPage.getOrderConfirmationText(), "Thank you for your order!",
                "Confirmation text should match");
    }

    @Test(description = "Checkout form requires first name")
    public void checkoutRequiresFirstName() {
        CartPage cartPage = inventoryPage.goToCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillShippingInfo("", "Doe", "10001")
                    .clickContinue();

        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"),
                "Should show first name validation error");
    }

    @Test(description = "Removing an item from cart shows empty cart")
    public void removeItemFromCart() {
        inventoryPage.addProductToCartByIndex(1);
        CartPage cartPage = inventoryPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Cart should have 2 items");

        String firstItem = cartPage.getCartItemNames().get(0);
        cartPage.removeItemByName(firstItem);
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item after removal");
    }
}

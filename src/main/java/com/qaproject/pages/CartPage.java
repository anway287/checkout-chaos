package com.qaproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for SauceDemo Cart page.
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    public int getCartItemCount() {
        return cartItems.size();
    }

    public List<String> getCartItemNames() {
        return cartItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_name")).getText())
                .collect(Collectors.toList());
    }

    public CartPage removeItemByName(String itemName) {
        cartItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name"))
                        .getText().equals(itemName))
                .findFirst()
                .ifPresent(item -> item.findElement(By.cssSelector("[id^='remove']")).click());
        return this;
    }

    public CheckoutPage proceedToCheckout() {
        waitForClickable(checkoutButton).click();
        return new CheckoutPage();
    }

    public InventoryPage continueShopping() {
        waitForClickable(continueShoppingButton).click();
        return new InventoryPage();
    }

    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }
}

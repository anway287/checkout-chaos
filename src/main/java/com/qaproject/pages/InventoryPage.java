package com.qaproject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for SauceDemo Inventory (Products) page.
 * URL: https://www.saucedemo.com/inventory.html
 */
public class InventoryPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement hamburgerMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public String getPageHeading() {
        return waitForVisible(By.className("title")).getText();
    }

    public int getProductCount() {
        return inventoryItems.size();
    }

    public List<String> getProductNames() {
        return inventoryItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_name")).getText())
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return inventoryItems.stream()
                .map(item -> item.findElement(By.className("inventory_item_price")).getText())
                .map(price -> Double.parseDouble(price.replace("$", "")))
                .collect(Collectors.toList());
    }

    public InventoryPage addProductToCartByIndex(int index) {
        List<WebElement> addButtons = driver.findElements(By.cssSelector(".btn_inventory"));
        waitForClickable(addButtons.get(index)).click();
        return this;
    }

    public InventoryPage addProductToCartByName(String productName) {
        inventoryItems.stream()
                .filter(item -> item.findElement(By.className("inventory_item_name"))
                        .getText().equals(productName))
                .findFirst()
                .ifPresent(item -> item.findElement(By.cssSelector(".btn_inventory")).click());
        return this;
    }

    public int getCartItemCount() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public CartPage goToCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
        return new CartPage();
    }

    public InventoryPage sortBy(String visibleText) {
        new Select(sortDropdown).selectByVisibleText(visibleText);
        return this;
    }

    public LoginPage logout() {
        waitForClickable(hamburgerMenu).click();
        waitForClickable(logoutLink).click();
        return new LoginPage();
    }
}

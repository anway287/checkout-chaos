package com.qaproject.tests;

import com.qaproject.pages.InventoryPage;
import com.qaproject.pages.LoginPage;
import com.qaproject.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Test suite for the Inventory (Products) page on SauceDemo.
 *
 * Test cases:
 *  - 6 products displayed
 *  - Sort by price low-to-high is correct
 *  - Sort by name A-Z is correct
 *  - Adding item updates cart badge count
 *  - Adding multiple items reflects correct count
 */
public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void login() {
        inventoryPage = new LoginPage()
                .open(ConfigReader.getBaseUrl())
                .enterUsername(ConfigReader.getValidUsername())
                .enterPassword(ConfigReader.getValidPassword())
                .clickLogin();
    }

    @Test(description = "Inventory page displays exactly 6 products")
    public void inventoryHasSixProducts() {
        Assert.assertEquals(inventoryPage.getProductCount(), 6,
                "SauceDemo should show 6 products");
    }

    @Test(description = "Products can be sorted by Price (Low to High)")
    public void sortByPriceLowToHigh() {
        inventoryPage.sortBy("Price (low to high)");
        List<Double> prices = inventoryPage.getProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Prices should be in ascending order. Got: " + prices.get(i) + " > " + prices.get(i + 1));
        }
    }

    @Test(description = "Products can be sorted by Name (A to Z)")
    public void sortByNameAtoZ() {
        inventoryPage.sortBy("Name (A to Z)");
        List<String> names = inventoryPage.getProductNames();

        for (int i = 0; i < names.size() - 1; i++) {
            Assert.assertTrue(names.get(i).compareToIgnoreCase(names.get(i + 1)) <= 0,
                    "Names should be in alphabetical order");
        }
    }

    @Test(description = "Adding one item updates cart badge to 1")
    public void addingOneItemUpdatesBadge() {
        inventoryPage.addProductToCartByIndex(0);
        Assert.assertEquals(inventoryPage.getCartItemCount(), 1,
                "Cart badge should show 1 after adding one item");
    }

    @Test(description = "Adding three items shows badge count of 3")
    public void addingThreeItemsUpdatesBadge() {
        inventoryPage.addProductToCartByIndex(0)
                     .addProductToCartByIndex(1)
                     .addProductToCartByIndex(2);
        Assert.assertEquals(inventoryPage.getCartItemCount(), 3,
                "Cart badge should show 3 after adding three items");
    }
}

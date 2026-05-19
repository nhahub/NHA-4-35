package com.SauceDemo.Swanglabs.TestCase;

import com.SauceDemo.Swanglabs.Bases.BaseTest;
import Pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
@Epic("Product Catalog Subsystem")
@Feature("Catalog Navigation & Actions Matrix")
@Owner("Omar Saeed")
public class inventoryTest extends BaseTest {

    @Test(description = "Verify Successful Product Addition to Cart from Catalog Page")
    @Story("Cart Quick Actions")
    @Description("This test verifies that executing the add-to-cart process from the main inventory page updates the cart state so it is no longer empty.")
    public void AddToCartSuccessfully() {
        LoginPage loginPage = new LoginPage(getDriver());
       Boolean ActualResult= loginPage
                .login("standard_user", "secret_sauce")
                .AddToCartProcess()
                .isCartEmpty();

        Assert.assertTrue(!ActualResult, "The Items Didn't Added Successfully");

    }

    @Test(description = "Verify Clicking Product Name Link Navigates to Detailed Product Page")
    @Story("Catalog Navigation Flows")
    @Description("This test validates that clicking on a product's textual title successfully forwards the user to the dedicated Product Details Page (PDP).")
    public void verifyClickProductNameNavigatesToDetailPage() {
        LoginPage loginPage = new LoginPage(getDriver());

        Boolean IsProductPageLoaded = loginPage
                .login("standard_user", "secret_sauce")
                .ClickOnProductNameSauce_Labs_Backpack()
                .IS_ProductDetailsPageLoaded();

        Assert.assertTrue(IsProductPageLoaded, "ProductPageNotLoaded");
    }

    @Test(description = "Verify Clicking Product Image Navigates to Detailed Product Page")
    @Story("Catalog Navigation Flows")
    @Description("This test validates that the product image acts as an active hyperlink and correctly redirects the user to the Product Details View.")
    public void verifyClickProductImageNavigatesToDetailPage() {
        LoginPage loginPage = new LoginPage(getDriver());

        Boolean IsProductPageLoaded = loginPage
                .login("standard_user", "secret_sauce")
                .ClickOnProductImage()
                .IS_ProductDetailsPageLoaded();

        Assert.assertTrue(IsProductPageLoaded, "ProductPageNotLoaded");

    }

    @Test(description = "Verify 'Back to Products' Action Returns User Seamlessly to Main Catalog")
    @Story("Catalog Navigation Flows")
    @Description("This test ensures that after diving into a product's details, using the secondary 'Back to Products' action successfully returns the user to the primary inventory matrix.")
    public void verifyBackFromDetailReturnsToInventory() {
        LoginPage loginPage = new LoginPage(getDriver());

        Boolean IsInventoryPageLoaded = loginPage
                .login("standard_user", "secret_sauce")
                .ClickOnProductImage()
                .ClickOnBactToProductsButton()
                .IsInventoryPageLoaded();

        Assert.assertTrue(IsInventoryPageLoaded, "ProductPageNotLoaded");

    }

    @Test(description = "Verify Shopping Cart Floating Icon Navigates Directly to Cart Overview Page")
    @Story("Catalog Navigation Flows")
    @Description("This test verifies the global navigation anchor: clicking the cart icon from the inventory page must route the user straight to the active Shopping Cart checklist page.")
    public void verifyCartIconNavigatesToCartPage() {
        LoginPage loginPage = new LoginPage(getDriver());

        Boolean IsInventoryPageLoaded = loginPage
                .login("standard_user", "secret_sauce")
                .ClickOnCartBadge()
                .IsCartPageLoaded();

        Assert.assertTrue(IsInventoryPageLoaded, "ProductPageNotLoaded");
    }
    @Test(description = "Verify Dynamic Product Catalog Sorting from Lowest to Highest Price Matrix")
    @Story("Catalog Filter Validations")
    @Description("This test checks the UI sorting algorithm by selecting 'Price (low to high)' and mathematically ensuring that every consecutive float price is greater than or equal to the predecessor.")
    public void testSortProductsByPriceLowToHigh() {
        LoginPage loginPage = new LoginPage(getDriver());
        List<Double> actualPrices = loginPage
                .login("standard_user", "secret_sauce")
                .selectSortOption("lohi")
                .getProductPrices();

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices, "Error in Sorting The Items");
    }
}

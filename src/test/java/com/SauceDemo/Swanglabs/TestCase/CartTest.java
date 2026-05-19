package com.SauceDemo.Swanglabs.TestCase;

import com.SauceDemo.Swanglabs.Bases.BaseTest;
import Pages.CartPage;
import Pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
@Epic("Shopping Cart Subsystem")
@Feature("Cart Actions & Navigation Matrix")
@Owner("Nancy Osama")
public class CartTest extends BaseTest {

    @Test(description = "Verify Cart is Fully Cleared After Removing All Added Products")
    @Story("Product Removal Flow")
    @Description("This test ensures that when a user adds multiple items to the cart and subsequently removes them all, the dynamic cart state properly updates to empty.")
    public void removeProductFromCartTestAndVerifyCartIsEmpty() {
        LoginPage loginPage = new LoginPage(getDriver());
        Boolean ActualResult = loginPage
                .Load()
                .login("standard_user", "secret_sauce")
                .AddSauce_Labs_Backpack()
                .AddSauce_Labs_Bike_Light()
                .ClickOnCartBadge()
                .removeBackpack()
                .removeBikeLight()
                .isCartEmpty();

        Assert.assertTrue(ActualResult, "The Cart not Empty after pressed on Remove buttons");
    }

    @Test(description = "Verify Seamless Redirection from Cart to Checkout Information Page")
    @Story("Checkout Pipeline Initiation")
    @Description("This test validates the critical E-Commerce path: adding items to the cart and clicking the Checkout button to ensure the checkout subsystem loads properly.")
    public void navigateToCheckoutTest() {
        LoginPage loginPage = new LoginPage(getDriver());
        Boolean ActualResult = loginPage
                .Load()
                .login("standard_user", "secret_sauce")
                .AddSauce_Labs_Backpack()
                .AddSauce_Labs_Bike_Light()
                .ClickOnCartBadge()
                .clickCheckout()
                .IsCheckoutPageLoaded();
        Assert.assertTrue(ActualResult, "The Checkout Page Not Loaded");
    }

    @Test(description = "Verify 'Continue Shopping' Button Redirects Users Back to Product Catalog")
    @Story("Cart Navigation Flows")
    @Description("This test verifies that the 'Continue Shopping' secondary action successfully sends the user back to the inventory page with states intact.")
    public void continueShoppingNavigationTest() {
        LoginPage loginPage = new LoginPage(getDriver());
        Boolean ActualResult = loginPage
                .Load()
                .login("standard_user", "secret_sauce")
                .AddSauce_Labs_Backpack()
                .AddSauce_Labs_Bike_Light()
                .ClickOnCartBadge()
                .ClickOnContinueShopping()
                .IsInventoryPageLoaded();

        Assert.assertTrue(ActualResult, "The Inventory Page Not Loaded");
    }

    @Test(description = "Verify Dynamic Cart Badge and List Quantities Match Added Items Number")
    @Story("Cart Metrics Validation")
    @Description("This test performs a numeric assertion on the cart list size to guarantee that adding exactly 2 items updates the total count integer correctly.")
    public void verifyMultipleProductsAddedToCartAsNumbers() {
        LoginPage loginPage = new LoginPage(getDriver());
        int ActualCartItems = loginPage
                .Load()
                .login("standard_user", "secret_sauce")
                .AddSauce_Labs_Backpack()
                .AddSauce_Labs_Bike_Light()
                .ClickOnCartBadge()
                .getProductCount();

        Assert.assertEquals(ActualCartItems, 2, "The Amount of items not equal.");
    }

    @Test(description = "Verify Strict Product Name Mapping and Content Consistency inside Cart List")
    @Story("Cart Metrics Validation")
    @Description("This test performs text-based verification on the items present in the cart, checking that the exact names ('Backpack' and 'Bike Light') are visible.")
    public void verifyMultipleProductsAddedToCartByNames() {
        LoginPage loginPage = new LoginPage(getDriver());
        CartPage ActualCartItems = loginPage
                .Load()
                .login("standard_user", "secret_sauce")
                .AddSauce_Labs_Backpack()
                .AddSauce_Labs_Bike_Light()
                .ClickOnCartBadge();

        Assert.assertTrue(ActualCartItems.containsProduct("Sauce Labs Backpack")
                        && ActualCartItems.containsProduct("Sauce Labs Bike Light"),
                "The Items Doesn't match");
    }
}
package com.SauceDemo.Swanglabs.TestCase;

import com.SauceDemo.Swanglabs.Bases.BaseTest;
import Pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
@Epic("Product Catalog Subsystem")
@Feature("Product Details Verification")
@Owner("Mina Atef")
public class ProductTest extends BaseTest {

    @Test(description = "Verify Product Title Consistency Between Catalog and Details Page")
    @Story("Product Content Validation")
    @Description("This test validates that when a user selects a specific item (Sauce Labs Backpack) from the main catalog, the redirected Product Details Page dynamically loads and renders the correct matching product title text.")
    public void ClickOnProductAndVerifyIfItTheSameProduct(){
        LoginPage loginPage = new LoginPage(getDriver());
        String ActualResult = loginPage
                .login("standard_user", "secret_sauce")
                .ClickOnProductNameSauce_Labs_Backpack()
                .GetProductName();

        Assert.assertEquals(ActualResult,"Sauce Labs Backpack","The Items Doesn't Match");
    }






}





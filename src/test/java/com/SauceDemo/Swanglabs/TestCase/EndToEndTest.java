package com.SauceDemo.Swanglabs.TestCase;

import com.SauceDemo.Swanglabs.Bases.BaseTest;
import Pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;


@Epic("End-to-End User Journeys")
@Feature("Happy Path Conversion Funnel")
@Owner("Fares Atef")
public class EndToEndTest extends BaseTest {

    @Test(description = "Verify End-to-End Successful Checkout and Order Placement Flow")
    @Story("End-to-End Successful Purchase")
    @Description("This test executes the complete E-Commerce happy path: adding items, providing valid shipping credentials, confirming the overview page, and verifying the final order success message.")
    public void successfulCheckoutFlow() {
        LoginPage loginPage = new LoginPage(getDriver());
        String ActualResult = loginPage
                .Load()
                .login("standard_user", "secret_sauce")
                .AddToCartProcess()
                .clickCheckout()
                .enterInformation("fares", "atef", "12")
                .clickContinue()
                .clickFinish()
                .getCompleteHeaderText();

        Assert.assertEquals(ActualResult, "Thank you for your order!");

    }

}

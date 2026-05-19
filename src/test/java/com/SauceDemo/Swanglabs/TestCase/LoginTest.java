package com.SauceDemo.Swanglabs.TestCase;

import com.SauceDemo.Swanglabs.Bases.BaseTest;
import Pages.InventoryPage;
import Pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Epic("Account Authentication")
@Feature("Login Management Flow")
@Owner("Amany Abdel Salam")
public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][]{
                {"standard_user", "secret_sauce", "success"},
                {"locked_out_user", "secret_sauce", "error"},
                {"invalid_user", "secret_sauce", "error"},
                {"", "", "error"},
                {"standard_user", "wrong_pass", "error"}
        };
    }

    @Test(dataProvider = "loginData")
    @Story("Verify system behavior against various user login scenarios")
    @Description("This test executes a comprehensive matrix of standard, locked-out, invalid, and empty credentials to ensure correct access token delegation or error message rendering.")
    public void loginTest(String user, String pass, String expectedResult) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage
                .Load()
                .login(user, pass);

        if (expectedResult.equals("error")) {
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Expected error message was not displayed for user: " + user);
        } else {
            InventoryPage inventoryPage = new InventoryPage(getDriver());
            Assert.assertTrue(inventoryPage.isTitleDisplayed(),
                    "Happy path failed! User was not redirected to Inventory Page: " + user);
        }
    }


}


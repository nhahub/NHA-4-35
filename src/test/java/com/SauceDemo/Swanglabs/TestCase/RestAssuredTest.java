package com.SauceDemo.Swanglabs.TestCase;

import com.SauceDemo.Swanglabs.API.RegisterAPI;
import com.SauceDemo.Swanglabs.Bases.BaseTest;
import io.qameta.allure.*;
import io.restassured.http.Cookie;
import org.testng.annotations.Test;

import java.util.List;
@Epic("Hybrid API-UI Optimization")
@Feature("Authentication Bypass Subsystem")
@Owner("Fares Atef")


public class RestAssuredTest extends BaseTest {

    @Test(description = "Verify UI Authentication Bypass Using RestAssured Session Cookies")
    @Story("Cookie Injection Flow")
    @Description("This advanced optimization test leverages RestAssured to execute backend registration, extracts the generation session cookies, and directly injects them into the Selenium WebDriver instance. This bypasses the slower UI login screen entirely to accelerate regression pipeline speed.")
    public void shouldLoginUsingCookies() {
        RegisterAPI registerAPI = new RegisterAPI();
        registerAPI.Register();
        List<Cookie> restAssuredCookies = registerAPI.getrestassuredCookies();
        getDriver().get("https://qacart-todo.herokuapp.com");
        injectCookiestoBrowser(restAssuredCookies);
        getDriver().get("https://qacart-todo.herokuapp.com/todo");
    }
}

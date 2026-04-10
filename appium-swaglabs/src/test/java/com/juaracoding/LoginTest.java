package com.juaracoding;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.juaracoding.drivers.DriverSingleton;
import com.juaracoding.pages.LoginPage;
import com.juaracoding.pages.ProductPage;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LoginTest {

    Logger logger = LoggerFactory.getLogger(LoginTest.class);

    private AppiumDriver driver;
    private LoginPage loginPage;
    private ProductPage productPage;

    @BeforeClass
    public void setUp() {
        // Initialize the Appium driver and calculator page
        logger.info("Initializing Appium driver and page objects");
        DriverSingleton.getInstance("Android");
        driver = DriverSingleton.getDriver();
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
    }

    @AfterClass
    public void tearDown() {
        // Close the Appium driver
        DriverSingleton.closeObjectInstance();
        logger.info("Closed Appium driver");
    }

    @Test(description = "Test login with valid credentials")
    public void testLoginWithValidCredentials() {
        logger.info("Testing login with valid credentials");
        loginPage.login("standard_user", "secret_sauce");
        String productTitle = productPage.getProductTitle();
        Assert.assertEquals(productTitle, "PRODUCTS", "Login failed with valid credentials");
        Set<String> allProductNames = new LinkedHashSet<String>();
        for (int i = 0; i < 3; i++) {
            List<WebElement> productNames = productPage.getProductName();
            for (WebElement product : productNames) {
                allProductNames.add(product.getText());
            }
            scrollToEnd();
        }
        System.out.println("All Product Names:");
        for (String name : allProductNames) {
            System.out.println(name);
        }
        logger.info("Successfully retrieved all product names");
    }

    // Scroll To End
    private void scrollToEnd() {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(1);"));
    }

}
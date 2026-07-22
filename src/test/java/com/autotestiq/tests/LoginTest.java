package com.autotestiq.tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.autotestiq.base.BaseTest;
import com.autotestiq.pages.InventoryPage;
import com.autotestiq.pages.LoginPage;
import com.autotestiq.utilities.ConfigReader;
import com.autotestiq.utilities.Log;

public class LoginTest extends BaseTest {

    private static final Logger logger = Log.getLogger(LoginTest.class);

    @Test(description = "Verify user can login with valid credentials")
    public void verifyValidLogin() {

        logger.info("========== Login Test Started ==========");

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        logger.info("Performing Login");

        loginPage.login(
                ConfigReader.getUsername(),
                ConfigReader.getPassword());

        logger.info("Validating Products Page");

        Assert.assertEquals(
                inventoryPage.getPageTitle(),
                "Products",
                "Login failed!");

        logger.info("Login Test Passed Successfully");
        logger.info("========== Login Test Finished ==========");
    }
}
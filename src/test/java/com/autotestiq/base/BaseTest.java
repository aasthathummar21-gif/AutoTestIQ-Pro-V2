package com.autotestiq.base;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.autotestiq.driver.DriverFactory;
import com.autotestiq.utilities.ConfigReader;
import com.autotestiq.utilities.Log;

public class BaseTest {

    protected WebDriver driver;

    private static final Logger logger = Log.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {

        logger.info("==============================================");
        logger.info("Starting Test Execution");

        // Initialize Driver
        DriverFactory.initDriver();

        // Get Driver
        driver = DriverFactory.getDriver();

        logger.info("Browser launched successfully");

        driver.manage().window().maximize();
        logger.info("Browser window maximized");

        driver.manage().deleteAllCookies();
        logger.info("Cookies deleted");

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));

        logger.info("Implicit Wait Applied : {} seconds",
                ConfigReader.getImplicitWait());

        driver.get(ConfigReader.getBaseUrl());

        logger.info("Navigated to URL : {}", ConfigReader.getBaseUrl());
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();

        logger.info("Browser closed successfully");
        logger.info("Test Execution Finished");
        logger.info("==============================================");
    }
}
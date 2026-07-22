package com.autotestiq.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.autotestiq.utilities.Log;

public class LoginPage {

    private WebDriver driver;

    private static final Logger logger = Log.getLogger(LoginPage.class);

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {

        logger.info("Entering Username : {}", user);

        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {

        logger.info("Entering Password");

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {

        logger.info("Clicking Login Button");

        driver.findElement(loginButton).click();
    }

    public void login(String user, String pass) {

        logger.info("Login Process Started");

        enterUsername(user);
        enterPassword(pass);
        clickLogin();

        logger.info("Login Process Completed");
    }

    public String getErrorMessage() {

        logger.info("Fetching Login Error Message");

        return driver.findElement(errorMessage).getText();
    }
}
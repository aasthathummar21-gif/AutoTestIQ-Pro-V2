package com.autotestiq.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.autotestiq.utilities.WaitUtility;

public class CheckoutPage {

    private WebDriver driver;

    // Locators
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");
    private final By backHomeButton = By.id("back-to-products");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterFirstName(String firstName) {
        WaitUtility.waitForVisibility(driver, firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WaitUtility.waitForVisibility(driver, lastNameField).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        WaitUtility.waitForVisibility(driver, postalCodeField).sendKeys(postalCode);
    }

    public void clickContinue() {
        WaitUtility.waitForClickable(driver, continueButton).click();
    }

    public void clickFinish() {
        WaitUtility.waitForClickable(driver, finishButton).click();
    }

    public void checkout(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickContinue();
    }

    public String getOrderConfirmationMessage() {
        return WaitUtility.waitForVisibility(driver, completeHeader).getText();
    }

    public void clickBackHome() {
        WaitUtility.waitForClickable(driver, backHomeButton).click();
    }
}
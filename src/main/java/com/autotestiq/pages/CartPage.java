package com.autotestiq.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.autotestiq.utilities.WaitUtility;

public class CartPage {

    private WebDriver driver;

    // Locators
    private final By cartTitle = By.cssSelector(".title");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions

    public String getCartTitle() {
        return WaitUtility.waitForVisibility(driver, cartTitle).getText();
    }

    public void clickCheckout() {
        WaitUtility.waitForClickable(driver, checkoutButton).click();
    }

    public void clickContinueShopping() {
        WaitUtility.waitForClickable(driver, continueShoppingButton).click();
    }

    public void removeBackpack() {
        WaitUtility.waitForClickable(driver, removeBackpackButton).click();
    }
}
package com.autotestiq.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.autotestiq.utilities.WaitUtility;

public class InventoryPage {

    private WebDriver driver;

    // Locators
    private final By pageTitle = By.cssSelector(".title");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");
    private final By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public String getPageTitle() {
        return WaitUtility.waitForVisibility(driver, pageTitle).getText();
    }

    public void addBackpackToCart() {
        WaitUtility.waitForClickable(driver, addToCartBackpack).click();
    }

    public void removeBackpackFromCart() {
        WaitUtility.waitForClickable(driver, removeBackpack).click();
    }

    public void openCart() {
        WaitUtility.waitForClickable(driver, cartIcon).click();
    }

    public String getCartCount() {
        return WaitUtility.waitForVisibility(driver, cartBadge).getText();
    }
}
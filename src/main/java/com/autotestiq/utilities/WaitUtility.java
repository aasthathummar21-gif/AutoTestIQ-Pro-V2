package com.autotestiq.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

    private WaitUtility() {
    }

    /**
     * Wait for Element Visibility
     */
    public static WebElement waitForVisibility(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait()));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

    }

    /**
     * Wait for Clickable Element
     */
    public static WebElement waitForClickable(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait()));

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));

    }

    /**
     * Wait for Invisibility
     */
    public static boolean waitForInvisibility(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait()));

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator));

    }

    /**
     * Wait for Page Title
     */
    public static boolean waitForTitleContains(WebDriver driver,
                                               String title) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait()));

        return wait.until(
                ExpectedConditions.titleContains(title));

    }

}
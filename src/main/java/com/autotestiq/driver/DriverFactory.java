package com.autotestiq.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.autotestiq.utilities.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverFactory() {
        // Prevent object creation
    }

    /**
     * Initialize WebDriver
     */
    public static void initDriver() {

        String browser = ConfigReader.getBrowser().trim().toLowerCase();

        switch (browser) {

            case "chrome":

                WebDriverManager.chromedriver().setup();

                ChromeOptions chromeOptions = new ChromeOptions();

                if (ConfigReader.isHeadless()) {
                    chromeOptions.addArguments("--headless=new");
                }

                driver.set(new ChromeDriver(chromeOptions));
                break;

            case "firefox":

                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                break;

            case "edge":

                WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                break;

            default:

                throw new RuntimeException("Invalid Browser Name : " + browser);
        }
    }

    /**
     * Get Driver
     */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * Quit Driver
     */
    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();
            driver.remove();

        }
    }
}
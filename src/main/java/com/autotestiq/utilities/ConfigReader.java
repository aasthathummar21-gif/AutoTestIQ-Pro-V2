package com.autotestiq.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ------------------------------------------------------------
 * Class Name   : ConfigReader
 * Author       : Aastha Thummar
 * Project      : AutoTestIQ-Pro V2
 * Description  : Reads configuration values from config.properties
 * ------------------------------------------------------------
 */

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        try (FileInputStream file =
                     new FileInputStream("src/main/resources/config.properties")) {

            properties.load(file);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load config.properties file.", e);

        }

    }

    //---------------------------------------------------------
    // Generic Property Reader
    //---------------------------------------------------------

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    //---------------------------------------------------------
    // Browser
    //---------------------------------------------------------

    public static String getBrowser() {
        return getProperty("browser");
    }

    //---------------------------------------------------------
    // Base URL
    //---------------------------------------------------------

    public static String getBaseUrl() {
        return getProperty("base.url");
    }

    //---------------------------------------------------------
    // Username
    //---------------------------------------------------------

    public static String getUsername() {
        return getProperty("username");
    }

    //---------------------------------------------------------
    // Password
    //---------------------------------------------------------

    public static String getPassword() {
        return getProperty("password");
    }

    //---------------------------------------------------------
    // Headless
    //---------------------------------------------------------

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }

    //---------------------------------------------------------
    // Implicit Wait
    //---------------------------------------------------------

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }

    //---------------------------------------------------------
    // Explicit Wait
    //---------------------------------------------------------

    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }

    //---------------------------------------------------------
    // Page Load Timeout
    //---------------------------------------------------------

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }

}
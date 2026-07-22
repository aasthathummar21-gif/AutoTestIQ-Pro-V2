package com.autotestiq.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    // Private constructor to prevent object creation
    private ScreenshotUtility() {
    }

    /**
     * Capture screenshot and return the saved file path
     */
    public static String captureScreenshot(WebDriver driver, String testName) {

        // Create screenshots folder if it doesn't exist
        String folderPath = System.getProperty("user.dir") + File.separator + "screenshots";
        File folder = new File(folderPath);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Generate timestamp
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Screenshot file path
        String filePath = folderPath
                + File.separator
                + testName
                + "_"
                + timeStamp
                + ".png";

        try {

            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File destination = new File(filePath);

            FileUtils.copyFile(source, destination);

            System.out.println("Screenshot saved successfully at:");
            System.out.println(filePath);

            return filePath;

        } catch (IOException e) {

            throw new RuntimeException("Failed to capture screenshot.", e);

        }

    }

}
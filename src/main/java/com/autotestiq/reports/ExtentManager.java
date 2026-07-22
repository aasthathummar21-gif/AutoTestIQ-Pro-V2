package com.autotestiq.reports;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {
    }

    public static ExtentReports getInstance() {

        if (extent == null) {

            String reportDir = System.getProperty("user.dir")
                    + File.separator + "reports";

            File directory = new File(reportDir);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            String reportPath = reportDir
                    + File.separator
                    + "ExtentReport.html";

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);

            spark.config().setDocumentTitle("AutoTestIQ-Pro Report");
            spark.config().setReportName("Automation Test Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "AutoTestIQ-Pro V2");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Java Version",
                    System.getProperty("java.version"));
            extent.setSystemInfo("OS",
                    System.getProperty("os.name"));

            System.out.println("Extent Report Initialized Successfully");

        }

        return extent;
    }

}
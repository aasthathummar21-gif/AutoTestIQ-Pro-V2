package com.autotestiq.reports;

import com.aventstack.extentreports.ExtentReports;

public class ExtentReport {

    private static final ExtentReports extent =
            ExtentManager.getInstance();

    private ExtentReport() {
    }

    public static ExtentReports getExtent() {
        return extent;
    }

}
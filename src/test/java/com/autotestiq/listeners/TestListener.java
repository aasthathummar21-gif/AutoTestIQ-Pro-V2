package com.autotestiq.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.autotestiq.reports.ExtentReport;

public class TestListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        System.out.println("===== Test Execution Started =====");

    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("===== Flushing Report =====");

        ExtentReport.getExtent().flush();

        System.out.println("===== Report Generated =====");

    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                ExtentReport.getExtent()
                        .createTest(result.getMethod().getMethodName());

        test.set(extentTest);

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");

    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip("Test Skipped");

    }

}
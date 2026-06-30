package com.orangehrm.listeners;

import com.orangehrm.reports.ExtentTestManager;
import com.orangehrm.utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTestManager.startTest(result.getName());

    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTestManager.getTest().pass("Test Passed");

    }

    @Override
    public void onTestFailure(ITestResult result) {

        String path =
                ScreenshotUtils.capture(result.getName());

        ExtentTestManager.getTest()

                .fail(result.getThrowable())

                .addScreenCaptureFromPath(path);

    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentTestManager.flush();

    }

}
package com.orangehrm.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    private static final ExtentReports extent =
            ExtentManager.getInstance();

    public static void startTest(String testName) {

        test.set(extent.createTest(testName));

    }

    public static ExtentTest getTest() {

        return test.get();

    }

    public static void flush() {

        extent.flush();

    }

}
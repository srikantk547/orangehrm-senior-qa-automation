package com.orangehrm.utils;

import com.orangehrm.driver.DriverFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class ScreenshotUtils {

    public static String capture(String testName) {

        try {

            File src = ((TakesScreenshot)
                    DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            String path = "screenshots/"
                    + testName
                    + ".png";

            FileUtils.copyFile(src, new File(path));

            return path;

        }

        catch (Exception e) {

            return "";

        }

    }

}
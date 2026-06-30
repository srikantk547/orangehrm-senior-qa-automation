package com.orangehrm.smoke;

import com.orangehrm.base.BaseTest;
import com.orangehrm.driver.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DriverTest extends BaseTest {

    @Test
    public void launchApplication() {

        String title = DriverFactory.getDriver().getTitle();

        System.out.println(title);

        Assert.assertTrue(title.contains("OrangeHRM"));

    }

}
package com.orangehrm.smoke;

import com.orangehrm.base.BaseTest;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    LoginPage loginPage = new LoginPage();

    DashboardPage dashboardPage = new DashboardPage();

    @Test

    public void verifySuccessfulLogin() {

        loginPage.login(

                ConfigReader.getProperty("username"),

                ConfigReader.getProperty("password")

        );

        Assert.assertTrue(

                dashboardPage.isDashboardDisplayed(),

                "Dashboard is not displayed."

        );

    }

}
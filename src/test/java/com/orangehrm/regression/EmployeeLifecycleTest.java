package com.orangehrm.regression;

import com.orangehrm.base.BaseTest;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.listeners.RetryAnalyzer;
import com.orangehrm.pages.EmployeePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PIMPage;
import com.orangehrm.utils.JsonUtils;
import com.orangehrm.utils.Employee;
import org.testng.annotations.Test;

public class EmployeeLifecycleTest extends BaseTest {

    LoginPage loginPage = new LoginPage();

    PIMPage pimPage = new PIMPage();

    EmployeePage employeePage = new EmployeePage();

    @Test(retryAnalyzer = RetryAnalyzer.class)

    public void createEmployee() {

        loginPage.login(

                ConfigReader.getProperty("username"),

                ConfigReader.getProperty("password")

        );

        pimPage.openAddEmployeePage();

        Employee employee = JsonUtils.getEmployee();

        employeePage.createEmployee(
                employee,
                "src/test/resources/files/employee.jpg"
        );

        String empId = employeePage.getEmployeeId();

        System.out.println("Employee ID : " + empId);

    }

}
package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import com.orangehrm.utils.Employee;
import org.openqa.selenium.By;

public class EmployeePage extends BasePage {

    private final By firstName =
            By.name("firstName");

    private final By lastName =
            By.name("lastName");

    private final By employeeImage =
            By.cssSelector("input.oxd-file-input");

    private final By saveButton =
            By.xpath("//button[@type='submit']");

    private final By employeeId =
            By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private final By employeeListMenu =
            By.xpath("//a[text()='Employee List']");

    private final By employeeIdSearch =
            By.xpath("(//input[contains(@class,'oxd-input')])[2]");

    private final By searchButton =
            By.xpath("//button[@type='submit']");

    private final By editButton =
            By.xpath("//i[contains(@class,'bi-pencil-fill')]");

    private final By deleteButton =
            By.xpath("//i[contains(@class,'bi-trash')]");

    private final By confirmDeleteButton =
            By.xpath("//button[normalize-space()='Yes, Delete']");

    private final By firstNameField =
            By.name("firstName");



    public void createEmployee(Employee employee,
                               String imagePath) {

        type(firstName, employee.getFirstName());

        type(lastName, employee.getLastName());

        uploadFile(employeeImage, imagePath);

        click(saveButton);

        waitForLoaderToDisappear();

    }

    public String getEmployeeId() {

        return getAttribute(employeeId, "value");

    }

}
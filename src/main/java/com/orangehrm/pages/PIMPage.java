package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.By;

public class PIMPage extends BasePage {

    private final By pimMenu =
            By.xpath("//span[text()='PIM']");

    private final By addEmployeeButton =
            By.xpath("//a[text()='Add Employee']");

    public void openAddEmployeePage() {

        click(pimMenu);

        click(addEmployeeButton);

    }

}
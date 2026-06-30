package com.orangehrm.pages;

import com.orangehrm.base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By txtUsername = By.name("username");

    private final By txtPassword = By.name("password");

    private final By btnLogin = By.xpath("//button[@type='submit']");

    public void login(String username, String password) {

        type(txtUsername, username);

        type(txtPassword, password);

        click(btnLogin);

    }

}
package com.orangehrm.base;

import com.orangehrm.driver.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {

        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }

    protected void click(By locator) {

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("oxd-form-loader")));

        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();

    }

    protected void type(By locator, String text) {

        WebElement element =
                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        element.clear();
        element.sendKeys(text);

    }

    protected String getText(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();

    }

    protected boolean isDisplayed(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();

    }

    protected void uploadFile(By locator, String filePath) {

        WebElement uploadElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));

        uploadElement.sendKeys(
                new java.io.File(filePath).getAbsolutePath());

    }

    protected void selectByVisibleText(By locator, String value) {

        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));

        select.selectByVisibleText(value);

    }

    protected String getAttribute(By locator, String attribute) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
                .getAttribute(attribute);

    }

    public void waitForLoaderToDisappear() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("oxd-form-loader")));
    }

}
package com.orangehrm.driver;

import com.orangehrm.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {}

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {

        if (driver.get() == null) {

            String browser = ConfigReader.getProperty("browser");

            switch (browser.toLowerCase()) {

                case "chrome":

                    WebDriverManager.chromedriver().setup();

                    driver.set(new ChromeDriver());

                    break;

                default:

                    throw new RuntimeException("Unsupported browser : " + browser);

            }

            driver.get().manage().window().maximize();

            driver.get().manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(
                            Integer.parseInt(
                                    ConfigReader.getProperty("implicit.wait")
                            )
                    )
            );

        }

        return driver.get();

    }

    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();

            driver.remove();

        }

    }

}
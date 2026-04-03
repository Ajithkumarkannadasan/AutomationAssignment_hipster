package org.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    private static WebDriver driver;

    // Get Driver
    public static WebDriver getDriver() {

        if (driver == null) {

            driver = new ChromeDriver();
            driver.manage().window().maximize();

        }

        return driver;
    }

    // Quit Driver
    public static void quitDriver() {

        if (driver != null) {

            driver.quit();
            driver = null;   // IMPORTANT: reset driver for next scenario

        }
    }
}
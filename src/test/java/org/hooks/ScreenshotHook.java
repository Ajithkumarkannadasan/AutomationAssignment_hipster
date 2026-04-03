package org.hooks;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

import org.base.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.utils.WebDriverUtils;

public class ScreenshotHook {

    WebDriver driver = DriverFactory.getDriver();

    @AfterStep
    public void takeScreenshot(Scenario scenario){

        WebDriverUtils utils = new WebDriverUtils(driver);

        String path = utils.takeScreenshot(scenario.getName());

        byte[] screenshot =
                ((org.openqa.selenium.TakesScreenshot) driver)
                        .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);

        scenario.attach(screenshot, "image/png", "Step Screenshot");
    }
}


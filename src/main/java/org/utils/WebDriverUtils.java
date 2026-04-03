package org.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class WebDriverUtils {

    private WebDriver driver;
    private WebDriverWait wait;

    public WebDriverUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Wait Methods

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForInvisible(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForManualCaptcha(int seconds) {

        try {
            System.out.println("Please solve the CAPTCHA manually within " + seconds + " seconds...");
            Thread.sleep(seconds * 1000L);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Basic Actions

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public void sendKeys(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public void clearField(By locator) {
        waitForVisibility(locator).clear();
    }

    public String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    // Dropdown Handling

    public void selectFirstOptionFromDropdown(By locator) {

        List<WebElement> options = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

        if(!options.isEmpty()) {
            options.get(0).click();
        }
    }

    // Mouse Actions

    public void hoverAndClick(By locator) {

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

        Actions actions = new Actions(driver);
        actions.moveToElement(element).pause(Duration.ofMillis(500)).perform();

        wait.until(ExpectedConditions.elementToBeClickable(locator));

        element.click();
    }

    // JavaScript Utilities

    public void jsClick(By locator) {

        WebElement element = waitForVisibility(locator);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();", element);
    }


    // ==============================
// Alert Handling
// ==============================

    public Alert switchToAlert() {

        wait.until(ExpectedConditions.alertIsPresent());

        return driver.switchTo().alert();
    }

    public void acceptAlert() {

        switchToAlert().accept();
    }

    public void dismissAlert() {

        switchToAlert().dismiss();
    }

    public String getAlertText() {

        return switchToAlert().getText();
    }

    public void sendKeysToAlert(String text) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        alert.sendKeys(text);
    }

    //Get text
    public double getAmount(By locator) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            String text = element.getText();

            String value = text.replace("$", "")
                    .replace(",", "")
                    .trim();

            return Double.parseDouble(value);

        } catch (Exception e) {

            throw new RuntimeException("Unable to fetch amount from UI for locator: " + locator);

        }
    }

    public String takeScreenshot(String fileName) {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir") +
                "/screenshots/" + fileName + "_" + System.currentTimeMillis() + ".png";

        try {
            FileUtils.copyFile(source, new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }

}
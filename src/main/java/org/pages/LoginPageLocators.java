package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.utils.WebDriverUtils;

public class LoginPageLocators {
    WebDriver driver;
    WebDriverUtils utils;
    public LoginPageLocators(WebDriver driver){ this.driver = driver; utils = new WebDriverUtils(driver); }

    // Email Field
    public static By emailField = By.xpath("//input[@placeholder='Enter Email']");

    // Password Field
    public static By passwordField = By.xpath("//input[@placeholder='Enter Password']");

    // Login Button
    public static By loginButton = By.xpath("//button[text()='Login']");

    // Actions
    public void enterEmail(String email) { utils.sendKeys(emailField, email); }
    public void enterPassword(String password) { utils.sendKeys(passwordField, password); }
    public void captchaClick() {utils.waitForManualCaptcha(25);}
    public void clickLogin() { utils.click(loginButton); }
    public String getPageTitle() { return driver.getTitle();  }


}

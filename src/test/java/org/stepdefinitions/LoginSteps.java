package org.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.pages.LoginPageLocators;
import org.utils.AssertionUtils;
import org.utils.ConfigReader;


public class LoginSteps {

    WebDriver driver;
    LoginPageLocators loginPage;

    @Given("User navigates to login page")
    public void user_navigates_to_login_page() {

        driver = DriverFactory.getDriver();

        String url = ConfigReader.getProperty("baseUrl");

        driver.navigate().to(url);

        // IMPORTANT
        loginPage = new LoginPageLocators(driver);
    }

    @When("User enters valid email and password")
    public void user_enters_valid_email_and_password() {

        String username = ConfigReader.getProperty("username");
        String password = ConfigReader.getProperty("password");

        loginPage.enterEmail(username);
        loginPage.enterPassword(password);
    }

    @And("User solves captcha manually")
    public void user_solves_captcha_manually() throws InterruptedException {
        loginPage.captchaClick();
    }

    @When("User clicks on login button")
    public void user_clicks_on_login_button() {

        loginPage.clickLogin();
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {

        String expected = ConfigReader.getProperty("Logintitle");
        String actualTitle = loginPage.getPageTitle();
        AssertionUtils.assertTitleContains(actualTitle,expected);

        System.out.println("Login successful");
    }
}
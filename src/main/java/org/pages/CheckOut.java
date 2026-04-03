package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.utils.WebDriverUtils;

import java.time.Duration;

public class CheckOut {


    WebDriver driver;
    WebDriverUtils utils;

    public CheckOut(WebDriver driver) {
        this.driver = driver;
        utils = new WebDriverUtils(driver);
    }

    //Locators
    By CheckInBTN = By.xpath("//button[normalize-space()='Check-in']");
    By CheckOutBTN = By.xpath("//button[normalize-space()='Check-out']");
    By SubTotalValue = By.xpath("//p[contains(text(),'$')]");
    By GoToPayments = By.xpath("//button[normalize-space()='Go to Payments']");
    By OptionMenu = By.xpath("//img[@alt='menu']");
    By AddNotesBTN = By.xpath("//li[normalize-space()='Add Notes']");
    By notesField = By.xpath("//textarea[@placeholder='Enter sale notes...']");
    By confirmNotesButton = By.xpath("//button[normalize-space()='Confirm']");




    //Click check in button
    public void ClickOnCheckInBTN() {
        utils.click(CheckInBTN);
    }

    //Click check out button
    public void ClickOnCheckOutBTN() {
        utils.click(CheckOutBTN);
    }

    public void SubTotalValue(String subTotalValue) {
        utils.getAmount(SubTotalValue);
    }

    public void ClickOnGoToPayments() {
        utils.click(GoToPayments);
    }

    public void ClickOnOptionMenu() {
        utils.click(OptionMenu);
    }

    public void ClickOnAddNotesBTN() {
        utils.click(AddNotesBTN);
    }

    public void enterNotes(String text) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement notes = wait.until(
                ExpectedConditions.visibilityOfElementLocated(notesField)
        );

        notes.clear();
        notes.sendKeys(text);
    }

    public void confirmNotes() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement confirm = wait.until(
                ExpectedConditions.elementToBeClickable(confirmNotesButton)
        );

        confirm.click();
    }



}

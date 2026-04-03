package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.utils.WebDriverUtils;

public class Payments {

    WebDriver driver;
    WebDriverUtils utils;
    double halfAmount;

    public Payments(WebDriver driver) {
        this.driver = driver;
        utils = new WebDriverUtils(driver);
    }

//Locators
    By CashBTN = By.xpath("//button[normalize-space()='CASH']");
    By OtherBTN = By.xpath("//button[normalize-space()='OTHER']");
    By AmountReceived = By.xpath("//p[normalize-space()='Amount Received']/following::input[1]");
    By ConfirmBTN = By.xpath("//button[normalize-space()='Confirm']");
    By ReferenceField = By.xpath("//input[@placeholder='e.g. Transaction #']");
    By amountDue = By.xpath("//p[normalize-space()='Amount Due']/following-sibling::p");

    // Get total payable amount
    public double getTotalValue() {
        return utils.getAmount(amountDue);
    }

    // Enter half amount
    public void enterHalfAmount() {

        double total = utils.getAmount(amountDue);
        double halfAmount = total / 2;

        utils.clearField(AmountReceived);
        utils.sendKeys(AmountReceived, String.format("%.2f", halfAmount));
    }

    public void ClickCashBTN() {
        utils.click(CashBTN);
    }

    public void ClickOtherBTN() {
        utils.click(OtherBTN);
    }

    public void ClickAmountReceived() {
        utils.click(AmountReceived);
    }

    public void clearAmountReceivedField() {
        utils.clearField(AmountReceived);
    }

    public void ClickConfirmBTN() {
        utils.click(ConfirmBTN);
    }

    public void ClickReferenceField() {
        utils.click(ReferenceField);
    }

    public void SendReferenceText() {
        utils.sendKeys(ReferenceField, "Testing purpose");
    }

    public void enterFullAmount() {

        double total = utils.getAmount(amountDue);

        utils.clearField(AmountReceived);
        utils.sendKeys(AmountReceived, String.format("%.2f", total));

    }



}

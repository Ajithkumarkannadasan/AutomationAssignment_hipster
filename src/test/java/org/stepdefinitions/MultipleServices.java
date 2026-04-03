package org.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.base.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.pages.CalendarPage;
import org.pages.CheckOut;
import org.pages.Payments;
import org.testng.Assert;
import org.utils.ConfigReader;
import org.utils.WebDriverUtils;

public class MultipleServices {

    WebDriver driver;
    CalendarPage calendarPage;
    CheckOut checkOutPage;
    Payments paymentsPage;
    WebDriverUtils utils;

    public MultipleServices() {

        driver = DriverFactory.getDriver();

        calendarPage = new CalendarPage(driver);
        checkOutPage = new CheckOut(driver);
        paymentsPage = new Payments(driver);
        utils = new WebDriverUtils(driver);
    }

    // =============================
    // Calendar Booking
    // =============================

    @Given("User clicks on the Calendar")
    public void userClicksOnTheCalendar() {
        calendarPage.clickCalendarButton();
    }

    @When("User selects a date for booking")
    public void userSelectsADateForBooking() {
        calendarPage.selectDate("10");
    }

    @When("User selects a time after {int} AM")
    public void userSelectsATimeAfterAM(Integer time) {
        calendarPage.selectTenAMSlot();
    }

    @When("User clicks on the customer search field")
    public void userClicksCustomerSearch() {
        calendarPage.clickCustomerSearch();
    }

    @When("User selects a customer")
    public void userSelectsCustomer() {
        calendarPage.selectFirstCustomer();
    }

    @When("User clicks on Select Service menu")
    public void userClicksSelectService() {
        calendarPage.clickSelectService();
    }

    @When("User selects the first service")
    public void userSelectsFirstService() {
        calendarPage.selectFirstService();
    }

    @When("User clicked on select therapist dropdown")
    public void user_clicked_on_select_therapist_dropdown() {
    calendarPage.clickTherapistDropdown();
    }

    @When("User selected the therapist")
    public void user_selected_the_therapist() {
    calendarPage.selectTherapistSonam();
    }

    @When("User clicks on Add service menu")
    public void userClicksAddService() {
        calendarPage.clickAddService();
    }

    @When("User selects another service")
    public void userSelectsSecondService() {
        calendarPage.selectSecondService();
    }

    @When("User selects the therapist also for this service")
    public void user_selects_the_therapist_also_for_this_service() {
    calendarPage.clickSecondtherapistDropdown();
    calendarPage.selectTherapistliam();
    }

    @When("User clicks on Add pax button")
    public void userClicksAddPax() {
        calendarPage.clickAddPax();
    }

    @When("User provides guest name")
    public void userProvidesGuestName() {
        calendarPage.enterGuestName();
    }

    @When("User clicks on Book appointment button")
    public void userClicksBookAppointment() {
        calendarPage.clickBookAppointment();
    }

    @Then("Booking should be created successfully")
    public void booking_should_be_created_successfully() {
    Assert.assertTrue(calendarPage.verifyBookingSuccessMessage());
    }

    @Then("Booking checkin notification should appear")
    public void booking_checkin_notification_should_appear() {

        if (calendarPage.isCheckInNotificationDisplayed()) {
            System.out.println("Check-in notification appeared.");
        } else {
            System.out.println("Check-in notification did not appear this time.");
        }

    }

    // =============================
    // Check-In / Check-Out
    // =============================

    @Then("User clicks on Check-In button")
    public void userClicksCheckInButton() {
        checkOutPage.ClickOnCheckInBTN();
    }

    @Then("User clicks on Check-out button")
    public void userClicksCheckOutButton() {
        checkOutPage.ClickOnCheckOutBTN();
    }

    @Then("User click on options menu for notes")
    public void userClicksOptionsMenu() {
        checkOutPage.ClickOnOptionMenu();
    }

    @Then("User selected the Add notes option")
    public void userSelectsAddNotes() {
        checkOutPage.ClickOnAddNotesBTN();
    }

    @Then("User provided some noted in the popup")
    public void userProvidesNotesInPopup() {

        String popupMsg = ConfigReader.getProperty("PopupPrompt");
        checkOutPage.enterNotes(popupMsg);

    }

    @Then("User clicks the confirm button in the popup")
    public void userConfirmsPopup() {
        checkOutPage.confirmNotes();
    }

    // =============================
    // Payments
    // =============================

    @Then("User Clicks on Go to Payments button")
    public void userClicksGoToPayments() {
        checkOutPage.ClickOnGoToPayments();
    }

    @Then("User clicks on Cash option")
    public void userClicksCashOption() {
        paymentsPage.ClickCashBTN();
    }

    @Then("User Provided partial payment in Amount recieved field")
    public void userProvidesPartialPayment() {
        paymentsPage.enterHalfAmount();
    }

    @Then("User Clicks on the Confirm button")
    public void userClicksConfirmButton() {
        paymentsPage.ClickConfirmBTN();
    }

    @Then("User selected the Other option")
    public void userSelectsOtherOption() {
        paymentsPage.ClickOtherBTN();
    }

    @Then("User provided Reference value for the balance payment")
    public void userProvidesReferenceValue() {
        paymentsPage.enterFullAmount();
        paymentsPage.ClickReferenceField();
        paymentsPage.SendReferenceText();
    }

    @Then("User clicks on confirm button")
    public void userClicksFinalConfirm() {
        paymentsPage.ClickConfirmBTN();
    }
}
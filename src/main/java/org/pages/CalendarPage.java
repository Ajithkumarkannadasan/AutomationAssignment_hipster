package org.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.utils.ConfigReader;
import org.utils.WebDriverUtils;

public class CalendarPage {

    WebDriver driver;
    WebDriverUtils utils;

    public CalendarPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new WebDriverUtils(driver);
    }

    // ==============================
    // Locators
    // ==============================

    By calendarButton =
            By.xpath("//button[contains(@class,'home_calendarShown')]");

    By slotLocator =
            By.xpath("//td[@data-row='40' and contains(@class,'emptySlot')]");

    By customerSearch =
            By.xpath("//div[contains(@class,'rightsidebar_customerSearch')]//input");

    By firstCustomer =
            By.xpath("(//div[contains(@class,'rightsidebar_customerItem')])[1]");

    By selectServiceDropdown =
            By.xpath("//p[text()='Select service']");

    By serviceOne =
            By.xpath("//span[contains(text(),'15 Mins Head Massage')]");

    By serviceTwo =
            By.xpath("//span[contains(text(),'60 Mins Body Therapy')]");

    By addService =
            By.xpath("//button[contains(text(),'Add service')]");

    By addPax =
            By.xpath("//button[contains(text(),'Add pax')]");

    By guestField =
            By.xpath("//input[@placeholder='Guest1 (Optional)']");

    By bookAppointmentButton =
            By.xpath("//button[text()='Book Appointment']");

    By therapistDropdown = By.xpath("//div[normalize-space()='Select therapist']");

    By secondtherapistDropdown = By.xpath("//div[normalize-space()='Select therapist'][1]");

    By therapistSonam = By.xpath("//span[@title='Sonam']");

    By therapistLiam = By.xpath("//span[@title='liam']");

    By bookingSuccessToast = By.xpath("//*[contains(text(),'Booking Created Successfully')]");

    By checkinSuccessToast =
            By.xpath("//*[contains(text(),'Booking Check-in')]");


    // ==============================
    // Page Actions
    // ==============================

    public void clickCalendarButton() {
        utils.click(calendarButton);
    }

    public void selectDate(String day) {

        By date =
                By.xpath("//div[contains(@class,'react-datepicker__day')" +
                        " and not(contains(@class,'outside-month'))" +
                        " and text()='" + day + "']");

        utils.click(date);
    }

    public void selectTenAMSlot() {

        utils.hoverAndClick(slotLocator);

        utils.waitForVisibility(customerSearch);
    }

    public void clickCustomerSearch() {
        utils.click(customerSearch);
    }

    public void selectFirstCustomer() {
        utils.click(firstCustomer);
    }

    public void clickSelectService() {
        utils.click(selectServiceDropdown);
    }

    public void selectFirstService() {
        utils.click(serviceOne);
    }

    public void selectSecondService() {
        utils.click(serviceTwo);
    }

    public void clickAddService() {
        utils.click(addService);
    }

    public void clickAddPax() {
        utils.click(addPax);
    }

    public void enterGuestName() {

        String guestName = ConfigReader.getProperty("Guest1Name");

        utils.sendKeys(guestField, guestName);
    }

    public void clickBookAppointment() {
        utils.click(bookAppointmentButton);
    }

    public boolean verifyBookingSuccessMessage() {

        String message = utils.getText(bookingSuccessToast);

        return message.contains("Booking Created");

    }

    public boolean isCheckInNotificationDisplayed() {

        try {
            String message = utils.getText(checkinSuccessToast);
            return message.contains("Check-in");
        } catch (Exception e) {
            return false;
        }

    }

    public void clickTherapistDropdown() {
        utils.click(therapistDropdown);
    }
    public void clickSecondtherapistDropdown() {
        utils.click(secondtherapistDropdown);
    }

    public void selectTherapistSonam() {
        utils.click(therapistSonam);
    }

    public void selectTherapistliam() {
        utils.click(therapistLiam);
    }

}
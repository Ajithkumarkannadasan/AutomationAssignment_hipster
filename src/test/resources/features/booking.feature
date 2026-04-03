Feature: Booking and Checkout

  As a registered user
  I want to create a booking and complete payment
  So that the booking is successfully confirmed

  Background:

    Given User navigates to login page
    When User enters valid email and password
    And User solves captcha manually
    And User clicks on login button
    Then User should be logged in successfully
    When User clicks on the Calendar
    When User selects a date for booking
    And User selects a time after 9 AM
    And User clicks on the customer search field
    And User selects a customer
    And User clicks on Select Service menu
    And User selects the first service
    And User clicked on select therapist dropdown
    And User selected the therapist

  Scenario: Booking Pax with 2 Services
    Given User clicks on Add service menu
    And User selects another service
    And User selects the therapist also for this service
    And User clicks on Add pax button
    And User provides guest name
    And User clicks on Book appointment button
    Then Booking should be created successfully
    Then User clicks on Check-In button
    And Booking checkin notification should appear
    And User clicks on Check-out button
    Then User click on options menu for notes
    And User selected the Add notes option
    Then User provided some noted in the popup
    And User clicks the confirm button in the popup
    Then User Clicks on Go to Payments button
    And User clicks on Cash option
    Then User Provided partial payment in Amount recieved field
    And User Clicks on the Confirm button
    Then User selected the Other option
    And User provided Reference value for the balance payment
    And User clicks on confirm button


  Scenario: Booking Pax with 1 Service
    Given User clicks on Add pax button
    And User provides guest name
    And User clicks on Book appointment button
    Then Booking should be created successfully
    Then User clicks on Check-In button
    And Booking checkin notification should appear
    And User clicks on Check-out button
    Then User click on options menu for notes
    And User selected the Add notes option
    Then User provided some noted in the popup
    And User clicks the confirm button in the popup
    Then User Clicks on Go to Payments button
    And User clicks on Cash option
    Then User Provided partial payment in Amount recieved field
    And User Clicks on the Confirm button
    Then User selected the Other option
    And User provided Reference value for the balance payment
    And User clicks on confirm button




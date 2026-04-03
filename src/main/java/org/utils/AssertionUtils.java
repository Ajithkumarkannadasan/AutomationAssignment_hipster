package org.utils;

import org.testng.Assert;

public class AssertionUtils {

    // Title Assertion
    public static void assertTitleEquals(String actual, String expected){

        Assert.assertEquals(actual, expected,
                "Page title does not match");
    }

    // Title Contains
    public static void assertTitleContains(String actual, String expected){

        Assert.assertTrue(actual.contains(expected),
                "Expected title text not found");
    }

    // Element Visible
    public static void assertElementVisible(boolean elementStatus){

        Assert.assertTrue(elementStatus,
                "Element is not visible on the page");
    }

    // URL Assertion
    public static void assertUrlContains(String actualUrl, String expectedUrl){

        Assert.assertTrue(actualUrl.contains(expectedUrl),
                "URL validation failed");
    }

}


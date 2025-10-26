package com.demoqa.tests.widgets;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.widgets.DatePickerPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DatePickerTest extends BaseTest {

    @Test
    public void testDateSelection() {
        DatePickerPage datePickerPage = new DatePickerPage(driver, wait);

        datePickerPage.open();
        String testDate = "05/15/2023";
        datePickerPage.setDate(testDate);

        String selectedDate = datePickerPage.getSelectedDate();
        Assert.assertEquals(selectedDate, testDate,
                "Selected date should match input date");
    }

    @Test
    public void testDateTimeSelection() {
        DatePickerPage datePickerPage = new DatePickerPage(driver, wait);

        datePickerPage.open();
        String testDateTime = "May 15, 2023 2:30 PM";
        datePickerPage.setDateAndTime(testDateTime);

        String selectedDateTime = datePickerPage.getSelectedDateTime();
        Assert.assertTrue(selectedDateTime.contains("May 15, 2023"),
                "Selected date time should contain expected values");
    }
}
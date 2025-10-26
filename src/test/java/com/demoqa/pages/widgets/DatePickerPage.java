package com.demoqa.pages.widgets;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePickerPage extends BasePage {

    private final By dateInput = By.id("datePickerMonthYearInput");
    private final By dateAndTimeInput = By.id("dateAndTimePickerInput");
    private final By monthSelect = By.className("react-datepicker__month-select");
    private final By yearSelect = By.className("react-datepicker__year-select");

    public DatePickerPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(BASE_URL + "/date-picker");
    }

    public void setDate(String date) {
        click(dateInput);
        driver.findElement(dateInput).sendKeys(Keys.CONTROL + "a");
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(dateInput).sendKeys(Keys.ENTER);
    }

    public String getSelectedDate() {
        return getAttribute(dateInput, "value");
    }

    public void setDateAndTime(String dateTime) {
        click(dateAndTimeInput);
        driver.findElement(dateAndTimeInput).sendKeys(Keys.CONTROL + "a");
        driver.findElement(dateAndTimeInput).sendKeys(dateTime);
        driver.findElement(dateAndTimeInput).sendKeys(Keys.ENTER);
    }

    public String getSelectedDateTime() {
        return getAttribute(dateAndTimeInput, "value");
    }
}
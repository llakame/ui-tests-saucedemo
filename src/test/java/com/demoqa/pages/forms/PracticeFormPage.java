package com.demoqa.pages.forms;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeFormPage extends BasePage {

    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By userEmail = By.id("userEmail");
    private final By genderMale = By.xpath("//label[text()='Male']");
    private final By userNumber = By.id("userNumber");
    private final By dateOfBirth = By.id("dateOfBirthInput");
    private final By hobbiesSports = By.xpath("//label[text()='Sports']");
    private final By uploadPicture = By.id("uploadPicture");
    private final By currentAddress = By.id("currentAddress");
    private final By submitButton = By.id("submit");
    private final By modalTitle = By.id("example-modal-sizes-title-lg");

    public PracticeFormPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(BASE_URL + "/automation-practice-form");
    }

    public void fillForm(String fName, String lName, String email, String phone,
                         String address, String filePath) {
        type(firstName, fName);
        type(lastName, lName);
        type(userEmail, email);
        click(genderMale);
        type(userNumber, phone);
        setDateOfBirth("15 May 1990");
        selectHobbies();
        uploadFile(filePath);
        setAddress(address);
    }

    public void setDateOfBirth(String date) {
        click(dateOfBirth);
        driver.findElement(dateOfBirth).sendKeys(Keys.CONTROL + "a");
        driver.findElement(dateOfBirth).sendKeys(date);
        driver.findElement(dateOfBirth).sendKeys(Keys.ENTER);
    }

    public void selectHobbies() {
        click(hobbiesSports);
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadPicture).sendKeys(filePath);
    }

    public void setAddress(String address) {
        type(currentAddress, address);
    }

    public void submitForm() {
        scrollToElement(submitButton);
        WebElement submitElement = driver.findElement(submitButton);
        js.executeScript("arguments[0].click();", submitElement);
    }

    public boolean isModalDisplayed() {
        return isElementVisible(modalTitle);
    }

    public String getModalTitle() {
        return getText(modalTitle);
    }
}
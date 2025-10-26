package com.demoqa.pages.elements;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextBoxPage extends BasePage {

    private final By userNameInput = By.id("userName");
    private final By userEmailInput = By.id("userEmail");
    private final By currentAddressInput = By.id("currentAddress");
    private final By permanentAddressInput = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By outputDiv = By.id("output");
    private final By nameOutput = By.id("name");
    private final By emailOutput = By.id("email");

    public TextBoxPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(BASE_URL + "/text-box");
    }

    public void fillForm(String name, String email, String currentAddress, String permanentAddress) {
        type(userNameInput, name);
        type(userEmailInput, email);
        type(currentAddressInput, currentAddress);
        type(permanentAddressInput, permanentAddress);
        scrollToElement(submitButton);
        click(submitButton);
    }

    public boolean isOutputDisplayed() {
        return isElementVisible(outputDiv);
    }

    public String getNameOutput() {
        return getText(nameOutput);
    }

    public String getEmailOutput() {
        return getText(emailOutput);
    }

    public String getEmailValidationClass() {
        return getAttribute(userEmailInput, "class");
    }
}
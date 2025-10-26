package com.demoqa.pages.elements;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextBoxPage extends BasePage {
    private By userName = By.id("userName");
    private By userEmail = By.id("userEmail");
    private By currentAddress = By.id("currentAddress");
    private By permanentAddress = By.id("permanentAddress");
    private By submitButton = By.id("submit");
    private By output = By.id("output");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
    }

    public void fillForm(String name, String email, String currentAddr, String permanentAddr) {
        type(userName, name);
        type(userEmail, email);
        type(currentAddress, currentAddr);
        type(permanentAddress, permanentAddr);
        click(submitButton);
    }

    public boolean isOutputDisplayed() {
        return isElementDisplayed(output);
    }
}
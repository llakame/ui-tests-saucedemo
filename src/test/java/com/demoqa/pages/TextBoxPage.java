package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {

    @FindBy(id = "userName")
    private WebElement fullNameInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Text Box page")
    public TextBoxPage open() {
        safeGet("https://demoqa.com/text-box");
        return this;
    }

    @Step("Enter full name: {fullName}")
    public TextBoxPage enterFullName(String fullName) {
        type(fullNameInput, fullName);
        return this;
    }

    @Step("Click submit button")
    public TextBoxPage submit() {
        click(submitButton);
        waitForSeconds(2);
        return this;
    }

    @Step("Check if page is loaded")
    public boolean isPageLoaded() {
        return driver.getCurrentUrl().contains("text-box");
    }
}
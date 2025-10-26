package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ButtonsPage extends BasePage {

    @FindBy(id = "doubleClickBtn")
    private WebElement doubleClickButton;

    @FindBy(id = "rightClickBtn")
    private WebElement rightClickButton;

    @FindBy(xpath = "//button[text()='Click Me']")
    private WebElement clickMeButton;

    @FindBy(id = "doubleClickMessage")
    private WebElement doubleClickMessage;

    @FindBy(id = "rightClickMessage")
    private WebElement rightClickMessage;

    @FindBy(id = "dynamicClickMessage")
    private WebElement dynamicClickMessage;

    private Actions actions;

    public ButtonsPage(WebDriver driver) {
        super(driver);
        this.actions = new Actions(driver);
    }

    @Step("Открыть страницу Buttons")
    public ButtonsPage open() {
        driver.get("https://demoqa.com/buttons");
        return this;
    }

    @Step("Выполнить двойной клик по кнопке")
    public ButtonsPage doubleClick() {
        actions.doubleClick(doubleClickButton).perform();
        return this;
    }

    @Step("Выполнить правый клик по кнопке")
    public ButtonsPage rightClick() {
        actions.contextClick(rightClickButton).perform();
        return this;
    }

    @Step("Выполнить обычный клик по кнопке")
    public ButtonsPage clickMe() {
        click(clickMeButton);
        return this;
    }

    @Step("Получить сообщение двойного клика")
    public String getDoubleClickMessage() {
        return getText(doubleClickMessage);
    }

    @Step("Получить сообщение правого клика")
    public String getRightClickMessage() {
        return getText(rightClickMessage);
    }

    @Step("Получить сообщение обычного клика")
    public String getDynamicClickMessage() {
        return getText(dynamicClickMessage);
    }
}
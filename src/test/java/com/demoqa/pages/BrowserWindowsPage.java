package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;

public class BrowserWindowsPage extends BasePage {

    @FindBy(id = "tabButton")
    private WebElement newTabButton;

    @FindBy(id = "sampleHeading")
    private WebElement sampleHeading;

    public BrowserWindowsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу Browser Windows")
    public BrowserWindowsPage open() {
        driver.get("https://demoqa.com/browser-windows");
        return this;
    }

    @Step("Нажать кнопку New Tab")
    public BrowserWindowsPage clickNewTabButton() {
        click(newTabButton);
        return this;
    }

    @Step("Переключиться на новую вкладку")
    public BrowserWindowsPage switchToNewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        return this;
    }

    @Step("Закрыть текущую вкладку и вернуться к основной")
    public BrowserWindowsPage closeTabAndReturn() {
        driver.close();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        return this;
    }

    @Step("Получить текст заголовка")
    public String getHeadingText() {
        return getText(sampleHeading);
    }

    @Step("Проверить отображение заголовка")
    public boolean isHeadingDisplayed() {
        return isElementDisplayed(sampleHeading);
    }
}
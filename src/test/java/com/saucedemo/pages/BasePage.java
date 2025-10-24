package com.saucedemo.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Увеличили таймаут
    }

    protected WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void automaticClick(By locator) {
        try {
            waitForClickable(locator).click();
        } catch (StaleElementReferenceException e) {
            // Повторяем клик если элемент устарел
            waitForClickable(locator).click();
        } catch (ElementClickInterceptedException e) {
            // Пробуем клик через JavaScript если элемент перекрыт
            WebElement element = waitForElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void automaticType(By locator, String text) {
        WebElement element = waitForElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String automaticGetText(By locator) {
        return waitForElement(locator).getText();
    }

    protected boolean automaticIsDisplayed(By locator) {
        try {
            waitForElement(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean waitForUrl(String urlPart) {
        return wait.until(ExpectedConditions.urlContains(urlPart));
    }

    // Новый метод: ждем пока страница полностью загрузится
    protected void waitForPageToLoad() {
        wait.until(driver -> {
            String state = ((JavascriptExecutor) driver).executeScript("return document.readyState;").toString();
            return state.equals("complete");
        });
    }
}
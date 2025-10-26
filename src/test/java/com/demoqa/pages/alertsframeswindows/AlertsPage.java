package com.demoqa.pages.alertsframeswindows;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage extends BasePage {

    private final By alertButton = By.id("alertButton");
    private final By confirmButton = By.id("confirmButton");
    private final By promptButton = By.id("promtButton"); // Обратите внимание: 'promt' а не 'prompt'
    private final By confirmResult = By.id("confirmResult");
    private final By promptResult = By.id("promptResult");

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(BASE_URL + "/alerts");
    }

    public void clickAlertButton() {
        // Используем JavaScript клик для большей надежности
        WebElement element = driver.findElement(alertButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void clickConfirmButton() {
        WebElement element = driver.findElement(confirmButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void clickPromptButton() {
        // Прокручиваем к элементу и используем JavaScript клик
        WebElement element = driver.findElement(promptButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public void sendTextToPrompt(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    public String getConfirmResult() {
        return getText(confirmResult);
    }

    public String getPromptResult() {
        return getText(promptResult);
    }

    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }
}
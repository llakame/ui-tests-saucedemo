package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {

    @FindBy(id = "alertButton")
    private WebElement alertButton;

    @FindBy(id = "confirmButton")
    private WebElement confirmButton;

    @FindBy(id = "promtButton")
    private WebElement promptButton;

    @FindBy(id = "confirmResult")
    private WebElement confirmResult;

    @FindBy(id = "promptResult")
    private WebElement promptResult;

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку для вызова простого alert")
    public void clickAlertButton() {
        alertButton.click();
    }

    @Step("Нажать кнопку для вызова confirm alert")
    public void clickConfirmButton() {
        confirmButton.click();
    }

    @Step("Нажать кнопку для вызова prompt alert")
    public void clickPromptButton() {
        promptButton.click();
    }

    @Step("Принять alert")
    public void acceptAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    @Step("Отклонить alert")
    public void dismissAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }

    @Step("Ввести текст в prompt alert: {text}")
    public void sendTextToPrompt(String text) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    @Step("Получить текст результата confirm")
    public String getConfirmResult() {
        return wait.until(ExpectedConditions.visibilityOf(confirmResult)).getText();
    }

    @Step("Получить текст результата prompt")
    public String getPromptResult() {
        return wait.until(ExpectedConditions.visibilityOf(promptResult)).getText();
    }

    @Step("Перейти на страницу Alerts")
    public void navigateToAlertsPage() {
        driver.get("https://demoqa.com/alerts");
    }
}
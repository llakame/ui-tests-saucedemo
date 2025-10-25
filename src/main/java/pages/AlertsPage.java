package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage extends BasePage {
    public final By alertButton = By.id("alertButton"); // измените на public
    private final By confirmButton = By.id("confirmButton");
    private final By promptButton = By.id("promtButton");
    private final By confirmResult = By.id("confirmResult");
    private final By promptResult = By.id("promptResult");

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/alerts");
    }

    public void triggerSimpleAlertAndAccept() {
        click(alertButton); // теперь этот метод будет доступен
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void triggerConfirmAlertAndAccept() {
        click(confirmButton);
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void triggerConfirmAlertAndDismiss() {
        click(confirmButton);
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public void triggerPromptAlertAndSendText(String text) {
        click(promptButton);
        wait.until(ExpectedConditions.alertIsPresent()).sendKeys(text);
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public String getConfirmResult() {
        return waitForElementVisible(confirmResult).getText();
    }

    public String getPromptResult() {
        return waitForElementVisible(promptResult).getText();
    }

    // Сделайте этот метод public
    public boolean isAlertPresent() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Сделайте этот метод public
    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    // Добавьте public метод для принятия алерта
    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }
}
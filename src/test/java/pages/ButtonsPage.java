package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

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

    public ButtonsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Выполнить двойной клик по кнопке")
    public void doubleClickButton() {
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleClickButton).perform();
    }

    @Step("Выполнить правый клик по кнопке")
    public void rightClickButton() {
        Actions actions = new Actions(driver);
        actions.contextClick(rightClickButton).perform();
    }

    @Step("Выполнить обычный клик по кнопке")
    public void clickButton() {
        clickMeButton.click();
    }

    @Step("Получить сообщение после двойного клика")
    public String getDoubleClickMessage() {
        return wait.until(ExpectedConditions.visibilityOf(doubleClickMessage)).getText();
    }

    @Step("Получить сообщение после правого клика")
    public String getRightClickMessage() {
        return wait.until(ExpectedConditions.visibilityOf(rightClickMessage)).getText();
    }

    @Step("Получить сообщение после обычного клика")
    public String getDynamicClickMessage() {
        return wait.until(ExpectedConditions.visibilityOf(dynamicClickMessage)).getText();
    }

    @Step("Перейти на страницу Buttons")
    public void navigateToButtonsPage() {
        driver.get("https://demoqa.com/buttons");
    }
}
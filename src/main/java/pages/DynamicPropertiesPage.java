package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicPropertiesPage extends BasePage {
    private final By enableAfterButton = By.id("enableAfter");
    private final By colorChangeButton = By.id("colorChange");
    private final By visibleAfterButton = By.id("visibleAfter");

    public DynamicPropertiesPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/dynamic-properties");
    }

    public void waitForButtonEnabled() {
        wait.until(ExpectedConditions.elementToBeClickable(enableAfterButton));
    }

    public void waitForButtonVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(visibleAfterButton));
    }

    public boolean isEnableButtonClickable() {
        return waitForElementVisible(enableAfterButton).isEnabled();
    }

    public boolean isVisibleButtonDisplayed() {
        return waitForElementVisible(visibleAfterButton).isDisplayed();
    }
}
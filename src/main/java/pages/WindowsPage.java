package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowsPage extends BasePage {
    private final By newTabButton = By.id("tabButton");
    private final By newWindowButton = By.id("windowButton");
    private final By sampleHeading = By.id("sampleHeading");

    public WindowsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/browser-windows");
    }

    public void openNewTab() {
        click(newTabButton);
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
    }

    public void switchToNewTab() {
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public void closeCurrentTabAndSwitchBack() {
        String currentWindow = driver.getWindowHandle();
        driver.close();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!currentWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public String getSampleHeadingText() {
        return waitForElementVisible(sampleHeading).getText();
    }
}
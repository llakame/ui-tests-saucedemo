package com.demoqa.pages.alertsframeswindows;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;

public class WindowsPage extends BasePage {

    private final By newTabButton = By.id("tabButton");
    private final By newWindowButton = By.id("windowButton");
    private final By newWindowMessageButton = By.id("messageWindowButton");
    private final By sampleHeading = By.id("sampleHeading");

    public WindowsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(BASE_URL + "/browser-windows");
    }

    public void openNewTab() {
        click(newTabButton);
    }

    public void openNewWindow() {
        click(newWindowButton);
    }

    public void switchToNewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }

    public void switchToMainWindow() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
    }

    public void closeCurrentTab() {
        driver.close();
    }

    public String getSampleHeadingText() {
        return getText(sampleHeading);
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    public void waitForNewWindow() {
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
    }
}
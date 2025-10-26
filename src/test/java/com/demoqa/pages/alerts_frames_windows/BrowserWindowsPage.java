package com.demoqa.pages.alerts_frames_windows;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.ArrayList;

public class BrowserWindowsPage extends BasePage {
    private By newTabButton = By.id("tabButton");
    private By sampleHeading = By.id("sampleHeading");

    public BrowserWindowsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/browser-windows");
    }

    public void openNewTab() {
        click(newTabButton);
    }

    public void switchToNewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }

    public String getNewTabText() {
        return getText(sampleHeading);
    }

    public void closeTabAndReturn() {
        driver.close();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
    }
}
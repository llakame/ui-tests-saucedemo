package com.demoqa.pages.widgets;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProgressBarPage extends BasePage {
    private By startStopButton = By.id("startStopButton");
    private By progressBar = By.xpath("//div[@role='progressbar']");

    public ProgressBarPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/progress-bar");
    }

    public void clickStartStop() {
        click(startStopButton);
    }

    public String getProgressValue() {
        return driver.findElement(progressBar).getAttribute("aria-valuenow");
    }

    public void waitForProgress(int targetValue) {
        wait.until(driver -> {
            String value = getProgressValue();
            return Integer.parseInt(value) >= targetValue;
        });
    }
}
package com.demoqa.pages.elements;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;

public class UploadDownloadPage extends BasePage {

    private final By downloadButton = By.id("downloadButton");
    private final By uploadButton = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");

    public UploadDownloadPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(BASE_URL + "/upload-download");
    }

    public void downloadFile() {
        click(downloadButton);
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadButton).sendKeys(filePath);
    }

    public String getUploadedFilePath() {
        return getText(uploadedFilePath);
    }

    public String getDownloadFilePath() {
        return System.getProperty("user.dir") + File.separator + "sampleFile.jpeg";
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;

public class UploadDownloadPage extends BasePage {
    private final By uploadInput = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");

    public UploadDownloadPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/upload-download");
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadInput).sendKeys(filePath);
    }

    public String getUploadedFileName() {
        return waitForElementVisible(uploadedFilePath).getText();
    }

    public String createTestFile() throws Exception {
        File file = new File("testfile.txt");
        file.createNewFile();
        return file.getAbsolutePath();
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextBoxPage extends BasePage {
    private final By userName = By.id("userName");
    private final By userEmail = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By output = By.id("output");

    public TextBoxPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
    }

    public void fillForm(String name, String email, String currentAddr, String permanentAddr) {
        type(userName, name);
        type(userEmail, email);
        type(currentAddress, currentAddr);
        type(permanentAddress, permanentAddr);
        click(submitButton);
    }

    public boolean isOutputDisplayed() {
        return waitForElementVisible(output).isDisplayed();
    }

    public String getEmailValidationClass() {
        return driver.findElement(userEmail).getAttribute("class");
    }
}
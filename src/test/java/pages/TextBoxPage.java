package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TextBoxPage extends BasePage {

    @FindBy(id = "userName")
    private WebElement fullNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "output")
    private WebElement outputDiv;

    @FindBy(css = "input[class*='field-error']")
    private WebElement errorField;

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить форму Text Box: имя = {fullName}, email = {email}")
    public void fillForm(String fullName, String email, String currentAddress, String permanentAddress) {
        fullNameInput.sendKeys(fullName);
        emailInput.sendKeys(email);
        currentAddressInput.sendKeys(currentAddress);
        permanentAddressInput.sendKeys(permanentAddress);
    }

    @Step("Нажать кнопку Submit")
    public void submitForm() {
        submitButton.click();
    }

    @Step("Проверить отображение результата")
    public boolean isOutputDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(outputDiv)).isDisplayed();
    }

    @Step("Получить текст результата")
    public String getOutputText() {
        return outputDiv.getText();
    }

    @Step("Проверить наличие ошибки валидации email")
    public boolean isEmailErrorDisplayed() {
        try {
            return errorField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Перейти на страницу Text Box")
    public void navigateToTextBoxPage() {
        driver.get("https://demoqa.com/text-box");
    }
}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TextBoxPage;

public class TextBoxTest extends BaseTest {

    @Test
    public void testSubmitValidData() {
        TextBoxPage textBoxPage = new TextBoxPage(driver, wait);
        textBoxPage.open();
        textBoxPage.fillForm("Иван Петров", "ivan@example.com",
                "ул. Примерная, 1", "ул. Постоянная, 2");

        Assert.assertTrue(textBoxPage.isOutputDisplayed(),
                "Ожидалось отображение блока с результатами");
    }

    @Test
    public void testInvalidEmailHighlight() {
        TextBoxPage textBoxPage = new TextBoxPage(driver, wait);
        textBoxPage.open();
        textBoxPage.fillForm("Иван Петров", "invalid-email",
                "ул. Примерная, 1", "ул. Постоянная, 2");

        String cssClass = textBoxPage.getEmailValidationClass();
        Assert.assertTrue(cssClass.contains("error") || cssClass.contains("field-error"),
                "Ожидалась подсветка невалидного email");
    }
}
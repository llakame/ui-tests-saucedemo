package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ButtonsPage;
import pages.TextBoxPage;

@Epic("Elements")
@Feature("Form Elements")
@Owner("Елизавета Литвинова")
public class ElementsTests extends BaseTest {

    @Test
    @Story("Успешное заполнение формы Text Box")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка отправки формы Text Box с валидными данными")
    public void testTextBoxWithValidData() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);

        textBoxPage.navigateToTextBoxPage();

        textBoxPage.fillForm(
                "Иван Иванов",
                "test@example.com",
                "ул. Пушкина, д. Колотушкина",
                "ул. Лермонтова, д. 25"
        );

        textBoxPage.submitForm();

        Assert.assertTrue(textBoxPage.isOutputDisplayed(), "Результат должен отображаться");
        String output = textBoxPage.getOutputText();
        Assert.assertTrue(output.contains("Иван Иванов"), "Результат должен содержать имя");
        Assert.assertTrue(output.contains("test@example.com"), "Результат должен содержать email");
    }

    @Test
    @Story("Невалидный email в форме Text Box")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверка валидации email в форме Text Box")
    public void testTextBoxWithInvalidEmail() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);

        textBoxPage.navigateToTextBoxPage();

        textBoxPage.fillForm(
                "Иван Иванов",
                "invalid-email",
                "ул. Пушкина, д. Колотушкина",
                "ул. Лермонтова, д. 25"
        );

        textBoxPage.submitForm();

        // Проверяем, что поле email имеет класс с ошибкой
        Assert.assertTrue(textBoxPage.isEmailErrorDisplayed(),
                "Поле email должно иметь ошибку валидации");
    }

    @Test
    @Story("Взаимодействие с кнопками")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка различных типов кликов по кнопкам")
    public void testButtonsInteractions() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);

        buttonsPage.navigateToButtonsPage();

        // Тест двойного клика
        buttonsPage.doubleClickButton();
        String doubleClickMessage = buttonsPage.getDoubleClickMessage();
        Assert.assertEquals(doubleClickMessage, "You have done a double click",
                "Сообщение двойного клика не совпадает");

        // Тест правого клика
        buttonsPage.rightClickButton();
        String rightClickMessage = buttonsPage.getRightClickMessage();
        Assert.assertEquals(rightClickMessage, "You have done a right click",
                "Сообщение правого клика не совпадает");

        // Тест обычного клика
        buttonsPage.clickButton();
        String dynamicClickMessage = buttonsPage.getDynamicClickMessage();
        Assert.assertEquals(dynamicClickMessage, "You have done a dynamic click",
                "Сообщение обычного клика не совпадает");
    }
}
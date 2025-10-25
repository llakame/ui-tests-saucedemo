package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

public class AlertsTest extends BaseTest {

    @Test
    public void testSimpleAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        // Простой алерт - сразу принимаем
        alertsPage.triggerSimpleAlertAndAccept();

        // Исправлено: упрощена проверка
        Assert.assertFalse(alertsPage.isAlertPresent(), "Алерт должен быть закрыт");
    }

    @Test
    public void testConfirmAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        // Alert с подтверждением - принимаем
        alertsPage.triggerConfirmAlertAndAccept();
        String confirmResult = alertsPage.getConfirmResult();
        Assert.assertTrue(confirmResult.contains("Ok"),
                "Ожидался текст подтверждения. Получено: " + confirmResult);

        // Перезагружаем страницу для второго теста
        alertsPage.open();

        // Alert с подтверждением - отклоняем
        alertsPage.triggerConfirmAlertAndDismiss();
        String dismissResult = alertsPage.getConfirmResult();
        Assert.assertTrue(dismissResult.contains("Cancel"),
                "Ожидался текст отмены. Получено: " + dismissResult);
    }

    @Test
    public void testPromptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        // Alert с вводом текста
        String testName = "Test User";
        alertsPage.triggerPromptAlertAndSendText(testName);

        String resultText = alertsPage.getPromptResult();
        Assert.assertTrue(resultText.contains(testName),
                "Ожидалось отображение введенного текста: " + testName + ". Получено: " + resultText);
    }

    @Test
    public void testAlertText() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();

        // Проверяем текст алерта
        alertsPage.click(alertsPage.alertButton); // теперь поле public
        String alertText = alertsPage.getAlertText();
        alertsPage.acceptAlert(); // теперь метод public

        // Исправлено: используем assertEquals вместо assertTrue
        Assert.assertEquals(alertText, "You clicked a button",
                "Текст алерта не соответствует ожидаемому. Получено: " + alertText);
    }
}
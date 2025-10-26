package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("Alerts, Frame & Windows")
@Feature("Alerts")
@Owner("Елизавета Литвинова")
public class AlertsTests extends BaseTest {

    @Test
    @Story("Работа с простым alert")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверка принятия простого alert")
    public void testSimpleAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.navigateToAlertsPage();
        alertsPage.clickAlertButton();
        alertsPage.acceptAlert();

        // Простой alert не возвращает результат, просто проверяем что нет исключений
        Assert.assertTrue(true, "Alert был успешно принят");
    }

    @Test
    @Story("Работа с confirm alert")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка принятия и отклонения confirm alert")
    public void testConfirmAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.navigateToAlertsPage();

        // Тест принятия confirm
        alertsPage.clickConfirmButton();
        alertsPage.acceptAlert();
        String confirmResult = alertsPage.getConfirmResult();
        Assert.assertEquals(confirmResult, "You selected Ok",
                "Результат принятия confirm не совпадает");

        // Тест отклонения confirm
        alertsPage.clickConfirmButton();
        alertsPage.dismissAlert();
        confirmResult = alertsPage.getConfirmResult();
        Assert.assertEquals(confirmResult, "You selected Cancel",
                "Результат отклонения confirm не совпадает");
    }

    @Test
    @Story("Работа с prompt alert")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка ввода текста в prompt alert")
    public void testPromptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.navigateToAlertsPage();
        alertsPage.clickPromptButton();
        alertsPage.sendTextToPrompt("Test User");

        String promptResult = alertsPage.getPromptResult();
        Assert.assertTrue(promptResult.contains("Test User"),
                "Результат prompt должен содержать введенный текст");
    }
}
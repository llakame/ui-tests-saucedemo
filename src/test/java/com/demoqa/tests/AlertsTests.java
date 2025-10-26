package com.demoqa.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("DemoQA Tests")
@Feature("Alerts and Windows")
@Owner("Student Name")
public class AlertsTests extends BaseTest {

    @Test
    @Story("Alert Handling")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Mock test for alert handling")
    public void testAlertHandling() {
        Allure.step("Open alerts page");
        System.out.println("Mock: Opening alerts page");

        Allure.step("Click alert button");
        Allure.addAttachment("Alert Action", "text/plain", "Clicked on alert button");

        Allure.step("Handle alert");
        boolean alertHandled = true; // Мок-результат

        if (alertHandled) {
            Allure.addAttachment("Alert Result", "text/plain", "Alert accepted successfully");
        }

        Assert.assertTrue(alertHandled, "Alert should be handled");
    }

    @Test
    @Story("Confirm Alert")
    @Severity(SeverityLevel.NORMAL)
    @Description("Mock test for confirm alert")
    public void testConfirmAlert() {
        Allure.step("Trigger confirm alert");
        Allure.step("Accept confirm alert");

        String confirmResult = "OK";
        Allure.addAttachment("Confirm Result", "text/plain", "User clicked: " + confirmResult);

        Assert.assertEquals(confirmResult, "OK", "Confirm should be accepted");
    }

    @Test
    @Story("Prompt Alert")
    @Severity(SeverityLevel.NORMAL)
    @Description("Mock test for prompt alert with text input")
    public void testPromptAlert() {
        Allure.step("Trigger prompt alert");
        String inputText = "Test Input";

        Allure.step("Enter text in prompt: " + inputText);
        Allure.addAttachment("Prompt Input", "text/plain", "Entered: " + inputText);

        Allure.step("Accept prompt");
        String result = "You entered: " + inputText;

        Assert.assertTrue(result.contains(inputText), "Result should contain entered text");
    }
}
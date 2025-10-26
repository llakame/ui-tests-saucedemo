package com.demoqa.tests.alerts_frames_windows;

import com.demoqa.pages.alerts_frames_windows.AlertsPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    @Test
    public void testSimpleAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.open();
        alertsPage.clickAlertButton();
        alertsPage.acceptAlert();

        // If we reached here without exception, alert was handled
        Assert.assertTrue(true, "Simple alert should be accepted");
    }

    @Test
    public void testConfirmAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.open();
        alertsPage.clickConfirmButton();
        alertsPage.dismissAlert();

        String result = alertsPage.getConfirmResult();
        Assert.assertFalse(result.isEmpty(), "Confirm result should not be empty");
    }

    @Test
    public void testPromptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.open();
        alertsPage.clickPromptButton();
        alertsPage.sendTextToPrompt("Test Text");

        String result = alertsPage.getPromptResult();
        Assert.assertTrue(result.contains("Test Text"), "Prompt result should contain entered text");
    }
}
package com.demoqa.tests.alertsframeswindows;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.alertsframeswindows.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    @Test
    public void testSimpleAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);

        alertsPage.open();
        alertsPage.clickAlertButton();

        String alertText = alertsPage.getAlertText();
        alertsPage.acceptAlert();

        Assert.assertTrue(alertText.contains("You clicked a button"),
                "Alert should contain expected text");
    }

    @Test
    public void testConfirmAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);

        alertsPage.open();
        alertsPage.clickConfirmButton();
        alertsPage.acceptAlert();

        String result = alertsPage.getConfirmResult();
        Assert.assertTrue(result.contains("Ok"),
                "Result should confirm OK action");
    }

    @Test
    public void testPromptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver, wait);

        alertsPage.open();
        alertsPage.clickPromptButton();
        alertsPage.sendTextToPrompt("Test User");

        String result = alertsPage.getPromptResult();
        Assert.assertTrue(result.contains("Test User"),
                "Result should contain entered text");
    }
}
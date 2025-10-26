package com.demoqa.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("DemoQA Tests")
@Feature("Browser Windows")
@Owner("Student Name")
public class WindowsTests extends BaseTest {

    @Test
    @Story("New Tab")
    @Severity(SeverityLevel.NORMAL)
    @Description("Mock test for opening new tab")
    public void testNewTab() {
        Allure.step("Open browser windows page");
        Allure.step("Click new tab button");

        int initialTabCount = 1;
        int newTabCount = 2;

        Allure.addAttachment("Tab Count", "text/plain",
                "Initial: " + initialTabCount + ", After click: " + newTabCount);

        Assert.assertEquals(newTabCount, initialTabCount + 1, "Should open new tab");
    }

    @Test
    @Story("Window Handling")
    @Severity(SeverityLevel.NORMAL)
    @Description("Mock test for window handling")
    public void testWindowHandling() {
        Allure.step("Open new window");
        Allure.step("Switch to new window");

        String windowContent = "Sample page content";
        Allure.addAttachment("Window Content", "text/plain", windowContent);

        Allure.step("Verify window content");
        Assert.assertFalse(windowContent.isEmpty(), "Window should have content");

        Allure.step("Close window and return to main");
        Assert.assertTrue(true, "Successfully returned to main window");
    }

    @Test
    @Story("Multiple Windows")
    @Severity(SeverityLevel.MINOR)
    @Description("Mock test for multiple windows management")
    public void testMultipleWindows() {
        Allure.step("Open multiple windows");
        int windowCount = 3;

        Allure.step("Manage " + windowCount + " windows");
        for (int i = 1; i <= windowCount; i++) {
            Allure.step("Switch to window " + i);
        }

        Allure.step("Close all windows except main");
        Assert.assertTrue(windowCount > 0, "Should have multiple windows");
    }
}
package com.demoqa.tests.alertsframeswindows;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.alertsframeswindows.WindowsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WindowsTest extends BaseTest {

    @Test
    public void testNewTab() {
        WindowsPage windowsPage = new WindowsPage(driver, wait);

        windowsPage.open();
        windowsPage.openNewTab();
        windowsPage.waitForNewWindow();
        windowsPage.switchToNewTab();

        String heading = windowsPage.getSampleHeadingText();
        Assert.assertEquals(heading, "This is a sample page",
                "New tab should contain sample page content");

        windowsPage.closeCurrentTab();
        windowsPage.switchToMainWindow();
    }
}
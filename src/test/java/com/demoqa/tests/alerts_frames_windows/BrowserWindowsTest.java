package com.demoqa.tests.alerts_frames_windows;

import com.demoqa.pages.alerts_frames_windows.BrowserWindowsPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserWindowsTest extends BaseTest {

    @Test
    public void testNewTab() {
        BrowserWindowsPage page = new BrowserWindowsPage(driver);

        page.open();
        page.openNewTab();
        page.switchToNewTab();

        String text = page.getNewTabText();
        Assert.assertFalse(text.isEmpty(), "New tab should have content");

        page.closeTabAndReturn();
    }
}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WindowsPage;

public class WindowsTest extends BaseTest {

    @Test
    public void testNewTab() {
        WindowsPage windowsPage = new WindowsPage(driver, wait);
        windowsPage.open();

        windowsPage.openNewTab();
        windowsPage.switchToNewTab();

        String headingText = windowsPage.getSampleHeadingText();
        Assert.assertEquals(headingText, "This is a sample page");

        windowsPage.closeCurrentTabAndSwitchBack();
    }
}
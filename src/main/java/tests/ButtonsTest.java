package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ButtonsPage;

public class ButtonsTest extends BaseTest {

    @Test
    public void testDifferentClickTypes() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);
        buttonsPage.open();

        // Двойной клик
        buttonsPage.performDoubleClick();
        Assert.assertEquals(buttonsPage.getDoubleClickMessage(),
                "You have done a double click");

        // Правый клик
        buttonsPage.performRightClick();
        Assert.assertEquals(buttonsPage.getRightClickMessage(),
                "You have done a right click");

        // Обычный клик
        buttonsPage.performSimpleClick();
        Assert.assertEquals(buttonsPage.getDynamicClickMessage(),
                "You have done a dynamic click");
    }
}
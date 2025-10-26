package com.demoqa.tests.elements;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.elements.ButtonsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {

    @Test
    public void testDoubleClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);

        buttonsPage.open();
        buttonsPage.doubleClickButton();

        String message = buttonsPage.getDoubleClickMessage();
        Assert.assertEquals(message, "You have done a double click",
                "Double click message should be displayed");
    }

    @Test
    public void testRightClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);

        buttonsPage.open();
        buttonsPage.rightClickButton();

        String message = buttonsPage.getRightClickMessage();
        Assert.assertEquals(message, "You have done a right click",
                "Right click message should be displayed");
    }

    @Test
    public void testDynamicClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver, wait);

        buttonsPage.open();
        buttonsPage.clickMeButton();

        String message = buttonsPage.getDynamicClickMessage();
        Assert.assertEquals(message, "You have done a dynamic click",
                "Dynamic click message should be displayed");
    }
}
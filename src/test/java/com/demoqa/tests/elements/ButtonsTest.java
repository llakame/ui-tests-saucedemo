package com.demoqa.tests.elements;

import com.demoqa.pages.elements.ButtonsPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {

    @Test
    public void testDoubleClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);

        buttonsPage.open();
        buttonsPage.doubleClickButton();

        String message = buttonsPage.getDoubleClickMessage();
        Assert.assertFalse(message.isEmpty(), "Double click message should not be empty");
    }

    @Test
    public void testRightClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);

        buttonsPage.open();
        buttonsPage.rightClickButton();

        String message = buttonsPage.getRightClickMessage();
        Assert.assertFalse(message.isEmpty(), "Right click message should not be empty");
    }

    @Test
    public void testSimpleClick() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);

        buttonsPage.open();
        buttonsPage.clickSimpleButton();

        String message = buttonsPage.getDynamicClickMessage();
        Assert.assertFalse(message.isEmpty(), "Dynamic click message should not be empty");
    }
}
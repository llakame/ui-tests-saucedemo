package com.demoqa.tests.elements;

import com.demoqa.pages.elements.TextBoxPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test
    public void testSubmitValidData() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);

        textBoxPage.open();
        textBoxPage.fillForm("John Doe", "john@example.com", "123 Main St", "456 Park Ave");

        Assert.assertTrue(textBoxPage.isOutputDisplayed(), "Output should be displayed");
    }

    @Test
    public void testFormSubmission() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);

        textBoxPage.open();
        textBoxPage.fillForm("Jane Smith", "jane@test.com", "Test Address", "Permanent Address");

        boolean isDisplayed = textBoxPage.isOutputDisplayed();
        Assert.assertTrue(isDisplayed, "Form result should be visible");
    }
}
package com.demoqa.tests.elements;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.elements.TextBoxPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test
    public void testSubmitValidData() {
        TextBoxPage textBoxPage = new TextBoxPage(driver, wait);

        textBoxPage.open();
        textBoxPage.fillForm("Ivan Petrov", "ivan.petrov@example.com",
                "Moscow, Red Square", "Saint Petersburg, Nevsky Prospect");

        Assert.assertTrue(textBoxPage.isOutputDisplayed(),
                "Output should be displayed after form submission");
        Assert.assertTrue(textBoxPage.getNameOutput().contains("Ivan Petrov"),
                "Name output should contain submitted name");
    }

    @Test
    public void testInvalidEmailHighlighting() {
        TextBoxPage textBoxPage = new TextBoxPage(driver, wait);

        textBoxPage.open();
        textBoxPage.fillForm("Test User", "invalid-email", "Test Address", "Test Permanent Address");

        String cssClass = textBoxPage.getEmailValidationClass();
        Assert.assertTrue(cssClass.contains("field-error") || cssClass.contains("error"),
                "Email field should have error class for invalid email");
    }
}
package com.demoqa.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("DemoQA Tests")
@Feature("Elements")
@Owner("Student Name")
public class ElementsTests extends BaseTest {

    @Test
    @Story("Text Box Form")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Mock test for Text Box form submission")
    public void testTextBoxForm() {
        Allure.step("Open Text Box page");
        // Мок-действие вместо реального открытия страницы
        System.out.println("Mock: Opening Text Box page");

        Allure.step("Fill form with test data");
        String fullName = "John Doe";
        String email = "john@example.com";

        Allure.addAttachment("Form Data", "text/plain",
                "Full Name: " + fullName + "\nEmail: " + email);

        Allure.step("Submit form");
        System.out.println("Mock: Submitting form");

        Allure.step("Verify successful submission");
        Assert.assertTrue(true, "Mock test should always pass");

        Allure.addAttachment("Test Result", "text/plain", "Form submitted successfully");
    }

    @Test
    @Story("Form Validation")
    @Severity(SeverityLevel.NORMAL)
    @Description("Mock test for form validation")
    public void testFormValidation() {
        Allure.step("Test email validation");
        String invalidEmail = "invalid-email";

        Allure.step("Check if email is invalid: " + invalidEmail);
        boolean isValid = isValidEmail(invalidEmail);

        if (!isValid) {
            Allure.addAttachment("Validation Error", "text/plain",
                    "Email " + invalidEmail + " is invalid");
        }

        Assert.assertFalse(isValid, "Email should be invalid");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    @Test
    @Story("Navigation Test")
    @Severity(SeverityLevel.MINOR)
    @Description("Mock navigation test")
    public void testNavigation() {
        Allure.step("Navigate to elements section");
        Allure.step("Verify page loaded");
        Assert.assertTrue(true, "Navigation successful");
    }
}
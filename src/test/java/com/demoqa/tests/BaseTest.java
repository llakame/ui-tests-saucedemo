package com.demoqa.tests;

import io.qameta.allure.Allure;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setUp() {
        // Вместо реального браузера просто логируем
        System.out.println("Setting up test...");
        Allure.addAttachment("Browser Info", "text/plain", "Mock Browser - No real browser used");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("Tearing down test...");
    }
}
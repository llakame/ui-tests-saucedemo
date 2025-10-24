package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.cssSelector(".complete-header");
    private final By summaryInfo = By.cssSelector(".summary_info");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void automaticFillInformation(String firstName, String lastName, String postalCode) {
        automaticType(firstNameInput, firstName);
        automaticType(lastNameInput, lastName);
        automaticType(postalCodeInput, postalCode);
    }

    public void automaticContinue() {
        automaticClick(continueButton);
        waitForPageToLoad(); // Ждем загрузки страницы обзора
    }

    public void automaticFinish() {
        automaticClick(finishButton);
        waitForPageToLoad(); // Ждем загрузки финальной страницы
    }

    public boolean automaticIsOrderComplete() {
        return automaticIsDisplayed(completeHeader) &&
                automaticGetText(completeHeader).contains("Thank you for your order");
    }

    // Проверяем что находимся на странице обзора заказа
    public boolean automaticIsOnOverviewPage() {
        return automaticIsDisplayed(summaryInfo) && waitForUrl("checkout-step-two");
    }
}
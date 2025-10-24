package com.saucedemo.tests;

import com.saucedemo.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AutomatedSaucedemoTests extends BaseTest {

    @Test
    public void automaticSuccessfulLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.automaticOpen();

        InventoryPage inventoryPage = loginPage.automaticLogin("standard_user", "secret_sauce");

        boolean isLoaded = inventoryPage.automaticIsLoaded();
        String title = inventoryPage.automaticGetTitle();

        Assert.assertTrue(isLoaded, "Страница товаров должна загрузиться. URL: " + driver.getCurrentUrl());
        Assert.assertEquals(title, "Products", "Заголовок должен быть 'Products'. Фактический: " + title);
    }

    @Test
    public void automaticFailedLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.automaticOpen();

        loginPage.automaticLoginExpectingError("locked_out_user", "secret_sauce");

        boolean isErrorDisplayed = loginPage.automaticIsErrorDisplayed();
        String errorText = loginPage.automaticGetErrorMessage();

        Assert.assertTrue(isErrorDisplayed, "Сообщение об ошибке должно отобразиться");
        Assert.assertTrue(errorText.contains("locked out") || errorText.contains("Sorry"),
                "Текст ошибки должен содержать информацию о блокировке. Фактический: " + errorText);
    }

    @Test
    public void automaticAddToCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.automaticOpen();

        InventoryPage inventoryPage = loginPage.automaticLogin("standard_user", "secret_sauce");

        // Добавляем товар и проверяем счетчик
        inventoryPage.automaticAddToCart("Sauce Labs Backpack");
        String cartCount = inventoryPage.automaticGetCartCount();
        Assert.assertEquals(cartCount, "1", "Счетчик корзины должен показывать 1. Фактический: " + cartCount);

        // Открываем корзину и проверяем товар
        CartPage cartPage = inventoryPage.automaticOpenCart();
        boolean isCartLoaded = cartPage.automaticIsLoaded();
        boolean isProductInCart = cartPage.automaticIsProductInCart("Sauce Labs Backpack");

        Assert.assertTrue(isCartLoaded, "Корзина должна загрузиться. URL: " + driver.getCurrentUrl());
        Assert.assertTrue(isProductInCart, "Товар 'Sauce Labs Backpack' должен быть в корзине");
    }

    @Test
    public void automaticCompletePurchaseTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.automaticOpen();

        InventoryPage inventoryPage = loginPage.automaticLogin("standard_user", "secret_sauce");
        inventoryPage.automaticAddToCart("Sauce Labs Backpack");

        CartPage cartPage = inventoryPage.automaticOpenCart();
        CheckoutPage checkoutPage = cartPage.automaticCheckout();

        // Заполняем информацию и продолжаем
        checkoutPage.automaticFillInformation("Test", "User", "12345");
        checkoutPage.automaticContinue();

        // Проверяем что мы на странице обзора
        boolean isOnOverview = checkoutPage.automaticIsOnOverviewPage();
        Assert.assertTrue(isOnOverview, "Должны быть на странице обзора заказа");

        // Завершаем заказ
        checkoutPage.automaticFinish();
        boolean isOrderComplete = checkoutPage.automaticIsOrderComplete();

        Assert.assertTrue(isOrderComplete, "Заказ должен быть успешно завершен");
    }
}
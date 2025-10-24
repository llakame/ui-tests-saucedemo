package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By inventoryContainer = By.id("inventory_container");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean automaticIsLoaded() {
        // Проверяем несколько элементов чтобы убедиться что страница загружена
        return waitForUrl("inventory") &&
                automaticIsDisplayed(pageTitle) &&
                automaticIsDisplayed(inventoryContainer);
    }

    public String automaticGetTitle() {
        return automaticGetText(pageTitle);
    }

    public void automaticAddToCart(String productName) {
        String xpath = String.format("//div[text()='%s']/ancestor::div[@class='inventory_item']//button", productName);
        automaticClick(By.xpath(xpath));

        // Ждем обновления счетчика корзины
        try {
            Thread.sleep(500); // Короткая пауза для обновления UI
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String automaticGetCartCount() {
        try {
            return automaticGetText(cartBadge);
        } catch (Exception e) {
            return "0";
        }
    }

    public CartPage automaticOpenCart() {
        automaticClick(cartLink);
        waitForPageToLoad(); // Ждем загрузки корзины
        return new CartPage(driver);
    }
}
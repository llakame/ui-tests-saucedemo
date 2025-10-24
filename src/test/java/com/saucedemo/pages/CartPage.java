package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By checkoutButton = By.id("checkout");
    private final By cartList = By.cssSelector(".cart_list");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean automaticIsLoaded() {
        // Ждем пока загрузится и заголовок и список корзины
        return automaticIsDisplayed(pageTitle) &&
                automaticIsDisplayed(cartList) &&
                automaticGetText(pageTitle).contains("Your Cart");
    }

    public boolean automaticIsProductInCart(String productName) {
        String xpath = String.format("//div[@class='inventory_item_name' and text()='%s']", productName);
        return automaticIsDisplayed(By.xpath(xpath));
    }

    public CheckoutPage automaticCheckout() {
        automaticClick(checkoutButton);
        waitForPageToLoad(); // Ждем загрузки страницы оформления
        return new CheckoutPage(driver);
    }
}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;
import utils.BaseTest;

public class ComprehensiveTestSuite extends BaseTest {

    @Test(priority = 1)
    public void testSuccessfulLogin() {
        System.out.println("=== ТЕСТ 1: Успешная авторизация ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        String title = productsPage.getPageTitle();

        Assert.assertEquals(title, "Products", "После успешного логина должна отображаться страница продуктов");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "URL должен содержать inventory.html");

        System.out.println("✅ Тест успешной авторизации пройден\n");
    }

    @Test(priority = 2)
    public void testFailedLoginWithInvalidCredentials() {
        System.out.println("=== ТЕСТ 2: Неудачная авторизация ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "wrong_password");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Должно отображаться сообщение об ошибке");
        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains("Username and password do not match"),
                "Сообщение об ошибке должно указывать на неверные данные");

        System.out.println("✅ Тест неудачной авторизации пройден\n");
    }

    @Test(priority = 3)
    public void testAddSingleProductToCart() {
        System.out.println("=== ТЕСТ 3: Добавление одного товара ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        // Сбрасываем корзину перед тестом
        productsPage.resetCart();

        productsPage.addProductToCart(0);

        // Переходим в корзину для проверки фактического количества
        productsPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        int cartCount = cartPage.getCartItemCount();

        Assert.assertEquals(cartCount, 1, "В корзине должен быть 1 товар");

        System.out.println("✅ Тест добавления одного товара пройден\n");
    }

    @Test(priority = 4)
    public void testAddMultipleProductsToCart() {
        System.out.println("=== ТЕСТ 4: Добавление нескольких товаров ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        // Сбрасываем корзину перед тестом
        productsPage.resetCart();

        // Добавляем три разных товара
        productsPage.addProductToCart(0);
        productsPage.addProductToCart(1);
        productsPage.addProductToCart(2);

        // Переходим в корзину для проверки ФАКТИЧЕСКОГО количества
        productsPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        int actualItemsInCart = cartPage.getCartItemCount();

        Assert.assertEquals(actualItemsInCart, 3,
                "В корзине должно быть 3 товара. Фактически в корзине: " + actualItemsInCart);

        System.out.println("✅ Тест добавления нескольких товаров пройден\n");
    }


    @Test(priority = 6)
    public void testCartPageDisplaysCorrectItems() {
        System.out.println("=== ТЕСТ 6: Проверка отображения товаров в корзине ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        // Сбрасываем корзину
        productsPage.resetCart();

        String productName = productsPage.getProductName(0);
        productsPage.addProductToCart(0);
        productsPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        String cartProductName = cartPage.getProductName(0);

        Assert.assertEquals(cartProductName, productName,
                "Название товара в корзине должно совпадать с добавленным товаром");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "В корзине должен быть 1 товар");

        System.out.println("✅ Тест отображения товаров в корзине пройден\n");
    }

    @Test(priority = 7)
    public void testCompleteCheckoutProcess() {
        System.out.println("=== ТЕСТ 7: Полный процесс оформления заказа ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        // Сбрасываем корзину
        productsPage.resetCart();

        productsPage.addProductToCart(0);
        productsPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCheckoutForm("John", "Doe", "12345");
        checkoutPage.completeCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutComplete(), "Заказ должен быть успешно оформлен");

        System.out.println("✅ Тест полного процесса оформления заказа пройден\n");
    }

    @Test(priority = 8)
    public void testCheckoutFormValidation() {
        System.out.println("=== ТЕСТ 8: Валидация формы оформления заказа ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        // Сбрасываем корзину
        productsPage.resetCart();

        productsPage.addProductToCart(0);
        productsPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickContinueWithEmptyForm();

        String errorMessage = checkoutPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("First Name is required"),
                "Должна отображаться ошибка валидации для обязательных полей");

        System.out.println("✅ Тест валидации формы пройден\n");
    }

    @Test(priority = 9)
    public void testProductSorting() {
        System.out.println("=== ТЕСТ 9: Проверка сортировки товаров ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        // Получаем первое имя товара до сортировки
        String firstProductNameBefore = productsPage.getProductName(0);

        // Сортируем от Z до A
        productsPage.selectSortOption("za");

        // Ждем обновления списка
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String firstProductNameAfter = productsPage.getProductName(0);

        Assert.assertNotEquals(firstProductNameAfter, firstProductNameBefore,
                "Первый товар должен измениться после сортировки");

        System.out.println("✅ Тест сортировки товаров пройден\n");
    }



    @Test(priority = 11)
    public void testLockedUserLogin() {
        System.out.println("=== ТЕСТ 11: Авторизация заблокированного пользователя ===");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Должно отображаться сообщение об ошибке");
        String errorText = loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains("Sorry, this user has been locked out"),
                "Сообщение об ошибке должно указывать на блокировку пользователя");

        System.out.println("✅ Тест авторизации заблокированного пользователя пройден\n");
    }
}
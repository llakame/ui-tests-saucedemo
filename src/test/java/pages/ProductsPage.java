package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle)).getText();
    }

    public void addProductToCart(int index) {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));

        List<WebElement> addButtons = driver.findElements(By.className("btn_inventory"));

        if (index < addButtons.size()) {
            WebElement button = addButtons.get(index);
            String buttonText = button.getText();
            String productName = getProductName(index);

            if ("Add to cart".equals(buttonText)) {
                button.click();
                System.out.println("✅ Добавлен товар: " + productName);

                // Ждем обновления кнопки
                try {
                    wait.until(ExpectedConditions.textToBe(
                            By.xpath("(//button[@class='btn_inventory'])[" + (index + 1) + "]"),
                            "Remove"
                    ));
                } catch (Exception e) {
                    // Игнорируем, если кнопка не обновилась сразу
                }
            }
        }
    }

    public void removeProductFromCart(int index) {
        try {
            List<WebElement> removeButtons = driver.findElements(
                    By.xpath("//button[text()='Remove']"));

            if (index < removeButtons.size()) {
                removeButtons.get(index).click();
                System.out.println("✅ Товар удален из корзины");
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при удалении товара");
        }
    }

    public int getCartItemCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartBadge));
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public String getProductName(int index) {
        List<WebElement> productNames = driver.findElements(
                By.className("inventory_item_name"));
        if (index < productNames.size()) {
            return productNames.get(index).getText();
        }
        return "Товар не найден";
    }

    public void selectSortOption(String option) {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        Select select = new Select(sortDropdown);
        select.selectByValue(option);
    }

    public void resetCart() {
        List<WebElement> removeButtons = driver.findElements(
                By.xpath("//button[text()='Remove']"));

        for (WebElement removeButton : removeButtons) {
            removeButton.click();
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("🔄 Корзина сброшена");
    }
}
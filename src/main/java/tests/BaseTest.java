package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Устанавливаем стратегию обработки неожиданных алертов
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Перед закрытием драйвера убедимся, что нет открытых алертов
        try {
            driver.switchTo().alert().dismiss();
        } catch (Exception e) {
            // Игнорируем, если алерта нет
        }

        if (driver != null) {
            driver.quit();
        }
    }

}
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicPropertiesPage;

public class DynamicPropertiesTest extends BaseTest {

    @Test
    public void testDynamicProperties() {
        DynamicPropertiesPage dynamicPage = new DynamicPropertiesPage(driver, wait);
        dynamicPage.open();

        // Ожидание активации кнопки
        dynamicPage.waitForButtonEnabled();
        Assert.assertTrue(dynamicPage.isEnableButtonClickable(),
                "Кнопка должна стать кликабельной");

        // Ожидание появления кнопки
        dynamicPage.waitForButtonVisible();
        Assert.assertTrue(dynamicPage.isVisibleButtonDisplayed(),
                "Кнопка должна стать видимой");
    }
}
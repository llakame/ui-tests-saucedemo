package com.demoqa.pages.widgets;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SliderPage extends BasePage {
    private By slider = By.xpath("//input[@type='range']");
    private By sliderValue = By.id("sliderValue");

    public SliderPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/slider");
    }

    public void setSliderValue(int value) {
        WebElement sliderElement = findElement(slider);
        Actions actions = new Actions(driver);

        int currentValue = Integer.parseInt(sliderElement.getAttribute("value"));
        int offset = (value - currentValue) * 2;

        actions.clickAndHold(sliderElement)
                .moveByOffset(offset, 0)
                .release()
                .perform();
    }

    public String getSliderValue() {
        return findElement(sliderValue).getAttribute("value");
    }
}
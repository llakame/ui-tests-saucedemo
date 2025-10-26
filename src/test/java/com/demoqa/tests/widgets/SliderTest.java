package com.demoqa.tests.widgets;

import com.demoqa.pages.widgets.SliderPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SliderTest extends BaseTest {

    @Test
    public void testSlider() {
        SliderPage page = new SliderPage(driver);

        page.open();
        page.setSliderValue(50);

        String value = page.getSliderValue();
        Assert.assertFalse(value.isEmpty(), "Slider should have a value");
    }

    @Test
    public void testSliderValue() {
        SliderPage page = new SliderPage(driver);

        page.open();
        page.setSliderValue(75);

        String value = page.getSliderValue();
        int intValue = Integer.parseInt(value);

        Assert.assertTrue(intValue > 0, "Slider value should be greater than 0");
    }
}